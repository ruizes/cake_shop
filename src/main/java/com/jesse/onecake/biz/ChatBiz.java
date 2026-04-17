package com.jesse.onecake.biz;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

@Service
public class ChatBiz {

    private final Map<Pattern, String> responseMap = new HashMap<>();

    public ChatBiz() {
        initResponses();
    }

    private void initResponses() {
        responseMap.put(Pattern.compile("你好|您好|hello|hi", Pattern.CASE_INSENSITIVE),
                "您好！欢迎光临蛋糕店，请问有什么可以帮助您的？");
        
        responseMap.put(Pattern.compile("蛋糕|糕点|面包|甜点", Pattern.CASE_INSENSITIVE),
                "我们店有各种美味的蛋糕和糕点，包括生日蛋糕、慕斯蛋糕、芝士蛋糕、马卡龙等。您可以在首页浏览我们的产品哦！");
        
        responseMap.put(Pattern.compile("价格|多少钱|贵|便宜", Pattern.CASE_INSENSITIVE),
                "我们的蛋糕价格从几十元到几百元不等，具体价格取决于蛋糕的种类、尺寸和定制需求。您可以在产品页面查看详细价格信息。");
        
        responseMap.put(Pattern.compile("配送|送货|快递|地址", Pattern.CASE_INSENSITIVE),
                "我们提供同城配送服务，下单后一般2-3小时内送达。偏远地区可能需要稍长一些时间。您也可以选择到店自提哦！");
        
        responseMap.put(Pattern.compile("预订|预约|定制|提前", Pattern.CASE_INSENSITIVE),
                "如果您需要定制蛋糕，建议提前1-2天预订，这样我们可以为您准备最新鲜的食材。特别是生日蛋糕和特殊造型的蛋糕，请务必提前预订哦！");
        
        responseMap.put(Pattern.compile("新鲜|保质期|保存|冷藏", Pattern.CASE_INSENSITIVE),
                "我们的蛋糕都是当天现做的，保证新鲜。奶油蛋糕建议冷藏保存，保质期约2-3天；芝士蛋糕可以保存3-5天。请尽快享用，口感最佳哦！");
        
        responseMap.put(Pattern.compile("支付|付款|支付宝|微信|支付方式", Pattern.CASE_INSENSITIVE),
                "我们支持多种支付方式，包括微信支付、支付宝和银行卡支付。下单时您可以选择最方便的支付方式。");
        
        responseMap.put(Pattern.compile("退款|退货|取消订单|取消", Pattern.CASE_INSENSITIVE),
                "如需取消订单，请联系我们的客服人员。蛋糕制作前可以全额退款；制作中或已制作完成，可能会收取部分费用。请提前联系我们协商解决。");
        
        responseMap.put(Pattern.compile("会员|积分|优惠|折扣|促销", Pattern.CASE_INSENSITIVE),
                "成为我们的会员可以享受积分兑换和会员专属优惠！注册会员后，每消费1元累计1积分，积分可以兑换蛋糕或优惠券。关注我们的公众号获取最新促销信息哦！");
        
        responseMap.put(Pattern.compile("联系|电话|地址|门店|营业时间", Pattern.CASE_INSENSITIVE),
                "我们的门店地址是：北京市朝阳区幸福路88号，营业时间是每天8:00-22:00。客服电话：400-123-4567。欢迎您的光临！");
        
        responseMap.put(Pattern.compile("生日|纪念日|节日|庆祝", Pattern.CASE_INSENSITIVE),
                "生日、纪念日等特殊日子，我们有专门的定制服务！您可以选择喜欢的造型、口味，还可以添加祝福语。提前预订还能享受优惠哦！");
        
        responseMap.put(Pattern.compile("口味|奶油|巧克力|水果|抹茶|芝士", Pattern.CASE_INSENSITIVE),
                "我们的蛋糕有多种口味可选：原味奶油、巧克力、抹茶、芒果、草莓、提拉米苏、黑森林等。奶油有动物奶油和植物奶油可选，推荐您尝试动物奶油，口感更细腻健康！");
        
        responseMap.put(Pattern.compile("谢谢|感谢|多谢", Pattern.CASE_INSENSITIVE),
                "不客气！很高兴能为您服务。如果您还有其他问题，随时可以问我哦~");
        
        responseMap.put(Pattern.compile("再见|拜拜|下次|byebye|bye", Pattern.CASE_INSENSITIVE),
                "感谢您的咨询！期待您的光临，祝您生活愉快，再见！");
    }

    public String getResponse(String userInput) {
        if (userInput == null || userInput.trim().isEmpty()) {
            return "请输入您的问题，我会尽力为您解答！";
        }
        
        String input = userInput.trim();
        
        for (Map.Entry<Pattern, String> entry : responseMap.entrySet()) {
            if (entry.getKey().matcher(input).find()) {
                return entry.getValue();
            }
        }
        
        return "非常抱歉，我暂时无法理解您的问题。您可以询问关于蛋糕种类、价格、配送、预订等方面的问题，我会尽力为您解答！";
    }
}
