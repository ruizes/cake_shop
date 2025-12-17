// 蛋糕DIY功能实现

// 全局变量
let selectedBase = null;
let selectedCream = null;
let selectedDecorations = [];
let notyf = new Notyf();

// 页面加载完成后初始化
$(document).ready(function() {
    // 初始化价格显示
    updatePriceDisplay();
    
    // 绑定保存配置按钮事件
    $('#saveConfigBtn').click(saveDiyConfig);
    
    // 绑定加入购物车按钮事件
    $('#addToCartBtn').click(addToCart);
    
    // 初始化蛋糕预览
    updateCakePreview();
});

// 选择蛋糕胚体
function selectBase(id, name, price, img) {
    selectedBase = {
        id: id,
        name: name,
        price: price,
        img: img
    };
    
    // 更新选中状态样式
    $('.material-item[data-id="' + id + '"]').addClass('selected').siblings().removeClass('selected');
    
    // 更新价格
    updatePriceDisplay();
    
    // 更新预览
    updateCakePreview();
    
    notyf.success('已选择: ' + name);
}

// 选择奶油
function selectCream(id, name, price, color, img) {
    selectedCream = {
        id: id,
        name: name,
        price: price,
        color: color,
        img: img
    };
    
    // 更新选中状态样式
    $('.material-item[data-id="' + id + '"]').addClass('selected').siblings().removeClass('selected');
    
    // 更新价格
    updatePriceDisplay();
    
    // 更新预览
    updateCakePreview();
    
    notyf.success('已选择: ' + name);
}

// 增加装饰数量
function increaseDecoration(id, name, price, img) {
    const existing = selectedDecorations.find(decoration => decoration.id === id);
    
    if (existing) {
        existing.quantity++;
    } else {
        selectedDecorations.push({
            id: id,
            name: name,
            price: price,
            img: img,
            quantity: 1
        });
    }
    
    // 更新输入框显示
    $('#decorationQty_' + id).val(selectedDecorations.find(d => d.id === id).quantity);
    
    // 更新价格
    updatePriceDisplay();
    
    // 更新已选装饰列表
    updateSelectedDecorationsList();
    
    // 更新预览
    updateCakePreview();
}

// 减少装饰数量
function decreaseDecoration(id) {
    const existing = selectedDecorations.find(decoration => decoration.id === id);
    
    if (existing && existing.quantity > 0) {
        existing.quantity--;
        
        // 更新输入框显示
        $('#decorationQty_' + id).val(existing.quantity);
        
        // 如果数量为0，从数组中移除
        if (existing.quantity === 0) {
            selectedDecorations = selectedDecorations.filter(decoration => decoration.id !== id);
        }
        
        // 更新价格
        updatePriceDisplay();
        
        // 更新已选装饰列表
        updateSelectedDecorationsList();
        
        // 更新预览
        updateCakePreview();
    }
}

// 根据类型筛选装饰
function filterDecorationsByType(type) {
    if (type === '') {
        // 显示所有装饰
        $('.decoration-item').show();
    } else {
        // 只显示指定类型的装饰
        $('.decoration-item').hide();
        $('.decoration-item[data-type="' + type + '"]').show();
    }
}

// 更新已选装饰列表显示
function updateSelectedDecorationsList() {
    const listContainer = $('#selectedDecorationsList');
    
    if (selectedDecorations.length === 0) {
        listContainer.html('<div class="empty-state"><p>暂无选择装饰</p></div>');
        return;
    }
    
    let html = '<div class="decoration-item-list">';
    
    selectedDecorations.forEach(decoration => {
        if (decoration.quantity > 0) {
            const totalPrice = (decoration.price * decoration.quantity).toFixed(2);
            html += `
                <div class="decoration-item-row">
                    <div class="decoration-item-info">
                        <img src="/images/${decoration.img}.jpg" alt="${decoration.name}" class="decoration-item-img">
                        <div>
                            <div class="decoration-item-name">${decoration.name}</div>
                            <div class="decoration-item-quantity">数量: ${decoration.quantity}</div>
                        </div>
                    </div>
                    <div style="display: flex; align-items: center; gap: 10px;">
                        <div class="decoration-item-price">¥${totalPrice}</div>
                        <button class="remove-decoration-btn" onclick="removeDecoration('${decoration.id}')">移除</button>
                    </div>
                </div>
            `;
        }
    });
    
    html += '</div>';
    listContainer.html(html);
}

// 移除装饰
function removeDecoration(id) {
    selectedDecorations = selectedDecorations.filter(decoration => decoration.id !== id);
    $('#decorationQty_' + id).val(0);
    updatePriceDisplay();
    updateSelectedDecorationsList();
    updateCakePreview();
    notyf.success('已移除装饰');
}

// 更新价格显示
function updatePriceDisplay() {
    let basePrice = selectedBase ? selectedBase.price : 0;
    let creamPrice = selectedCream ? selectedCream.price : 0;
    let decorationPrice = 0;
    
    selectedDecorations.forEach(decoration => {
        decorationPrice += decoration.price * decoration.quantity;
    });
    
    const totalPrice = basePrice + creamPrice + decorationPrice;
    
    // 更新价格明细
    $('#basePrice').text('¥' + basePrice.toFixed(2));
    $('#creamPrice').text('¥' + creamPrice.toFixed(2));
    $('#decorationPrice').text('¥' + decorationPrice.toFixed(2));
    $('#finalTotalPrice').text('¥' + totalPrice.toFixed(2));
    
    // 更新预览区域价格
    $('#totalPrice').text('¥' + totalPrice.toFixed(2));
}

// 更新蛋糕预览
function updateCakePreview() {
    const previewContainer = $('#cakePreview');
    
    if (!selectedBase && !selectedCream) {
        previewContainer.html(`
            <div class="preview-placeholder">
                <i class="fa fa-cake"></i>
                <p>选择材料开始DIY您的专属蛋糕</p>
            </div>
        `);
        return;
    }
    
    let previewHtml = '<div class="cake-preview-content">';
    
    // 蛋糕胚体预览
    if (selectedBase) {
        previewHtml += `
            <div class="cake-base-preview">
                <img src="/images/${selectedBase.img}.jpg" alt="${selectedBase.name}" style="width: 200px; height: 150px; object-fit: contain;">
                <div class="preview-label">${selectedBase.name}</div>
            </div>
        `;
    }
    
    // 奶油预览
    if (selectedCream) {
        previewHtml += `
            <div class="cake-cream-preview" style="margin-top: 10px;">
                <div class="cream-indicator" style="background-color: ${selectedCream.color || '#fff'}; width: 100px; height: 20px; border-radius: 4px; margin: 0 auto;"></div>
                <div class="preview-label">${selectedCream.name}</div>
            </div>
        `;
    }
    
    // 装饰预览
    if (selectedDecorations.length > 0) {
        const visibleDecorations = selectedDecorations.slice(0, 3); // 只显示前3个装饰
        previewHtml += '<div class="cake-decorations-preview" style="margin-top: 15px;">';
        visibleDecorations.forEach(decoration => {
            if (decoration.quantity > 0) {
                previewHtml += `
                    <div class="decoration-preview-item" style="display: inline-block; margin: 0 5px;">
                        <img src="/images/${decoration.img}.jpg" alt="${decoration.name}" style="width: 50px; height: 50px; object-fit: contain; border-radius: 4px;">
                        <div class="decoration-quantity">${decoration.quantity}</div>
                    </div>
                `;
            }
        });
        
        if (selectedDecorations.length > 3) {
            previewHtml += `<div class="more-decorations">+${selectedDecorations.length - 3} 更多装饰</div>`;
        }
        
        previewHtml += '</div>';
    }
    
    previewHtml += '</div>';
    previewContainer.html(previewHtml);
}

// 保存DIY配置
function saveDiyConfig() {
    // 验证是否选择了必要材料
    if (!selectedBase || !selectedCream) {
        notyf.error('请至少选择蛋糕胚体和奶油');
        return;
    }
    
    // 构建请求数据
    const diyData = {
        name: $('#diyCakeName').text(),
        baseId: selectedBase.id,
        creamId: selectedCream.id,
        decorations: selectedDecorations.filter(d => d.quantity > 0).map(d => ({
            decorationId: d.id,
            quantity: d.quantity
        })),
        description: 'DIY蛋糕配置'
    };
    
    // 发送保存请求
    $.ajax({
        url: '/diy/config',
        type: 'POST',
        contentType: 'application/json',
        data: JSON.stringify(diyData),
        success: function(response) {
            if (response.code === 200) {
                notyf.success('DIY配置保存成功！');
                // 可以在这里保存配置ID，用于后续操作
                localStorage.setItem('lastDiyConfigId', response.data.id);
            } else {
                notyf.error('保存失败: ' + (response.message || '未知错误'));
            }
        },
        error: function(xhr, status, error) {
            notyf.error('保存失败: ' + error);
        }
    });
}

// 加入购物车
function addToCart() {
    // 验证是否选择了必要材料
    if (!selectedBase || !selectedCream) {
        notyf.error('请至少选择蛋糕胚体和奶油');
        return;
    }
    
    // 先保存配置，然后加入购物车
    saveDiyConfig();
    
    // 这里可以添加加入购物车的逻辑
    notyf.success('已加入购物车！');
}

// 实时计算价格（API调用）
function calculatePriceViaAPI() {
    const diyData = {
        baseId: selectedBase ? selectedBase.id : null,
        creamId: selectedCream ? selectedCream.id : null,
        decorations: selectedDecorations.filter(d => d.quantity > 0).map(d => ({
            decorationId: d.id,
            quantity: d.quantity
        }))
    };
    
    $.ajax({
        url: '/diy/calculate-price',
        type: 'POST',
        contentType: 'application/json',
        data: JSON.stringify(diyData),
        success: function(response) {
            if (response.code === 200) {
                // 这里可以使用API返回的价格更新显示
                console.log('API计算价格:', response.data);
            }
        },
        error: function(xhr, status, error) {
            console.error('价格计算失败:', error);
        }
    });
}
