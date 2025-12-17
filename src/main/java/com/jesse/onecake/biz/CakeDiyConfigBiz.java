package com.jesse.onecake.biz;

import com.jesse.onecake.biz.base.BaseBiz;
import com.jesse.onecake.dto.CakeDiyDTO;
import com.jesse.onecake.dto.CakeDiyPreviewDTO;
import com.jesse.onecake.entity.*;
import com.jesse.onecake.mapper.CakeDiyConfigMapper;
import com.jesse.onecake.mapper.CakeDiyDecorationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class CakeDiyConfigBiz extends BaseBiz<CakeDiyConfigMapper, CakeDiyConfig> {

    @Autowired
    private CakeBaseBiz cakeBaseBiz;

    @Autowired
    private CakeCreamBiz cakeCreamBiz;

    @Autowired
    private CakeDecorationBiz cakeDecorationBiz;

    @Autowired
    private CakeDiyDecorationMapper cakeDiyDecorationMapper;

    /**
     * 创建DIY蛋糕配置
     */
    @Transactional
    public CakeDiyConfig createDiyConfig(CakeDiyDTO diyDTO) {
        // 生成ID
        String diyConfigId = UUID.randomUUID().toString().replace("-", "");
        Date now = new Date();

        // 计算价格
        double totalPrice = calculateTotalPrice(diyDTO.getBaseId(), diyDTO.getCreamId(), diyDTO.getDecorations());

        // 创建DIY配置
        CakeDiyConfig diyConfig = new CakeDiyConfig();
        diyConfig.setId(diyConfigId);
        diyConfig.setName(diyDTO.getName());
        diyConfig.setBaseId(diyDTO.getBaseId());
        diyConfig.setCreamId(diyDTO.getCreamId());
        diyConfig.setTotalPrice(totalPrice);
        diyConfig.setDescription(diyDTO.getDescription());
        diyConfig.setStatus("normal");
        diyConfig.setCreateTime(now);
        diyConfig.setUpdateTime(now);

        mapper.saveDiyConfig(diyConfig);

        // 保存装饰关联
        if (diyDTO.getDecorations() != null && !diyDTO.getDecorations().isEmpty()) {
            List<CakeDiyDecoration> decorations = new ArrayList<>();
            for (CakeDiyDTO.DecorationItemDTO item : diyDTO.getDecorations()) {
                CakeDiyDecoration decoration = new CakeDiyDecoration();
                decoration.setId(UUID.randomUUID().toString().replace("-", ""));
                decoration.setDiyConfigId(diyConfigId);
                decoration.setDecorationId(item.getDecorationId());
                decoration.setQuantity(item.getQuantity());
                decoration.setCreateTime(now);
                decorations.add(decoration);
            }
            cakeDiyDecorationMapper.batchSaveDecorations(decorations);
        }

        return diyConfig;
    }

    /**
     * 更新DIY蛋糕配置
     */
    @Transactional
    public CakeDiyConfig updateDiyConfig(String id, CakeDiyDTO diyDTO) {
        // 查询现有配置
        CakeDiyConfig existingConfig = mapper.findDiyConfigById(id);
        if (existingConfig == null) {
            throw new RuntimeException("DIY配置不存在");
        }

        Date now = new Date();

        // 计算价格
        double totalPrice = calculateTotalPrice(diyDTO.getBaseId(), diyDTO.getCreamId(), diyDTO.getDecorations());

        // 更新配置
        existingConfig.setName(diyDTO.getName());
        existingConfig.setBaseId(diyDTO.getBaseId());
        existingConfig.setCreamId(diyDTO.getCreamId());
        existingConfig.setTotalPrice(totalPrice);
        existingConfig.setDescription(diyDTO.getDescription());
        existingConfig.setUpdateTime(now);

        mapper.updateDiyConfig(existingConfig);

        // 删除旧的装饰关联
        cakeDiyDecorationMapper.deleteDecorationsByDiyConfigId(id);

        // 保存新的装饰关联
        if (diyDTO.getDecorations() != null && !diyDTO.getDecorations().isEmpty()) {
            List<CakeDiyDecoration> decorations = new ArrayList<>();
            for (CakeDiyDTO.DecorationItemDTO item : diyDTO.getDecorations()) {
                CakeDiyDecoration decoration = new CakeDiyDecoration();
                decoration.setId(UUID.randomUUID().toString().replace("-", ""));
                decoration.setDiyConfigId(id);
                decoration.setDecorationId(item.getDecorationId());
                decoration.setQuantity(item.getQuantity());
                decoration.setCreateTime(now);
                decorations.add(decoration);
            }
            cakeDiyDecorationMapper.batchSaveDecorations(decorations);
        }

        return existingConfig;
    }

    /**
     * 获取DIY蛋糕预览信息
     */
    public CakeDiyPreviewDTO getDiyPreview(String diyConfigId) {
        CakeDiyConfig diyConfig = mapper.findDiyConfigById(diyConfigId);
        if (diyConfig == null) {
            throw new RuntimeException("DIY配置不存在");
        }

        CakeDiyPreviewDTO previewDTO = new CakeDiyPreviewDTO();
        previewDTO.setId(diyConfig.getId() != null ? diyConfig.getId().toString() : null);
        previewDTO.setName(diyConfig.getName());
        previewDTO.setTotalPrice(diyConfig.getTotalPrice());
        previewDTO.setPreviewImg(diyConfig.getImg());

        // 设置胚体信息
        CakeBase base = cakeBaseBiz.getBaseById(diyConfig.getBaseId());
        if (base != null) {
            CakeDiyPreviewDTO.BaseInfoDTO baseInfo = new CakeDiyPreviewDTO.BaseInfoDTO();
            baseInfo.setId(base.getId() != null ? base.getId().toString() : null);
            baseInfo.setName(base.getName());
            baseInfo.setDescription(base.getDescription());
            baseInfo.setPrice(base.getPrice());
            baseInfo.setImg(base.getImg());
            previewDTO.setBaseInfo(baseInfo);
        }

        // 设置奶油信息
        CakeCream cream = cakeCreamBiz.getCreamById(diyConfig.getCreamId());
        if (cream != null) {
            CakeDiyPreviewDTO.CreamInfoDTO creamInfo = new CakeDiyPreviewDTO.CreamInfoDTO();
            creamInfo.setId(cream.getId() != null ? cream.getId().toString() : null);
            creamInfo.setName(cream.getName());
            creamInfo.setDescription(cream.getDescription());
            creamInfo.setPrice(cream.getPrice());
            creamInfo.setColor(cream.getColor());
            creamInfo.setImg(cream.getImg());
            previewDTO.setCreamInfo(creamInfo);
        }

        // 设置装饰信息
        List<CakeDiyDecoration> diyDecorations = cakeDiyDecorationMapper.findDecorationsByDiyConfigId(diyConfigId);
        if (diyDecorations != null && !diyDecorations.isEmpty()) {
            List<CakeDiyPreviewDTO.DecorationInfoDTO> decorationInfos = new ArrayList<>();
            for (CakeDiyDecoration diyDecoration : diyDecorations) {
                CakeDecoration decoration = cakeDecorationBiz.getDecorationById(diyDecoration.getDecorationId());
                if (decoration != null) {
                    CakeDiyPreviewDTO.DecorationInfoDTO decorationInfo = new CakeDiyPreviewDTO.DecorationInfoDTO();
                    decorationInfo.setId(decoration.getId() != null ? decoration.getId().toString() : null);
                    decorationInfo.setName(decoration.getName());
                    decorationInfo.setDescription(decoration.getDescription());
                    decorationInfo.setPrice(decoration.getPrice());
                    decorationInfo.setType(decoration.getType());
                    decorationInfo.setImg(decoration.getImg());
                    decorationInfo.setQuantity(diyDecoration.getQuantity());
                    decorationInfo.setTotalPrice(decoration.getPrice() * diyDecoration.getQuantity());
                    decorationInfos.add(decorationInfo);
                }
            }
            previewDTO.setDecorationInfos(decorationInfos);
        }

        // 设置价格明细
        CakeDiyPreviewDTO.PriceDetailDTO priceDetail = new CakeDiyPreviewDTO.PriceDetailDTO();
        priceDetail.setBasePrice(previewDTO.getBaseInfo() != null ? previewDTO.getBaseInfo().getPrice() : 0.0);
        priceDetail.setCreamPrice(previewDTO.getCreamInfo() != null ? previewDTO.getCreamInfo().getPrice() : 0.0);
        priceDetail.setDecorationsPrice(previewDTO.getDecorationInfos() != null ? 
            previewDTO.getDecorationInfos().stream().mapToDouble(CakeDiyPreviewDTO.DecorationInfoDTO::getTotalPrice).sum() : 0.0);
        priceDetail.setTotalPrice(diyConfig.getTotalPrice());
        previewDTO.setPriceDetail(priceDetail);

        return previewDTO;
    }

    /**
     * 实时计算价格
     */
    public double calculateTotalPrice(String baseId, String creamId, List<CakeDiyDTO.DecorationItemDTO> decorations) {
        double totalPrice = 0.0;

        // 胚体价格
        if (baseId != null) {
            CakeBase base = cakeBaseBiz.getBaseById(baseId);
            if (base != null) {
                totalPrice += base.getPrice();
            }
        }

        // 奶油价格
        if (creamId != null) {
            CakeCream cream = cakeCreamBiz.getCreamById(creamId);
            if (cream != null) {
                totalPrice += cream.getPrice();
            }
        }

        // 装饰价格
        if (decorations != null && !decorations.isEmpty()) {
            for (CakeDiyDTO.DecorationItemDTO item : decorations) {
                CakeDecoration decoration = cakeDecorationBiz.getDecorationById(item.getDecorationId());
                if (decoration != null) {
                    totalPrice += decoration.getPrice() * item.getQuantity();
                }
            }
        }

        return totalPrice;
    }

    /**
     * 根据ID获取DIY配置
     */
    public CakeDiyConfig getDiyConfigById(String id) {
        return mapper.findDiyConfigById(id);
    }
}
