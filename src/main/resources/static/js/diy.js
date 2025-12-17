// DIY蛋糕功能JavaScript

// 当前选择的配置
var currentConfig = {
    base: null,
    cream: null,
    decorations: []
};

// 数据缓存
var bases = [];
var creams = [];
var decorations = [];

// 加载所有DIY选项
function loadDiyOptions() {
    loadBases();
    loadCreams();
    loadDecorations();
}

// 加载蛋糕胚体
function loadBases() {
    $.ajax({
        url: '/diy/bases',
        type: 'GET',
        success: function(data) {
            bases = data;
            renderBaseSelection();
        },
        error: function(xhr, status, error) {
            console.error('加载胚体失败:', error);
        }
    });
}

// 加载奶油
function loadCreams() {
    $.ajax({
        url: '/diy/creams',
        type: 'GET',
        success: function(data) {
            creams = data;
            renderCreamSelection();
        },
        error: function(xhr, status, error) {
            console.error('加载奶油失败:', error);
        }
    });
}

// 加载装饰
function loadDecorations() {
    $.ajax({
        url: '/diy/decorations',
        type: 'GET',
        success: function(data) {
            decorations = data;
            renderDecorationSelection();
        },
        error: function(xhr, status, error) {
            console.error('加载装饰失败:', error);
        }
    });
}

// 渲染胚体选择
function renderBaseSelection() {
    var container = $('#baseSelection');
    container.empty();
    
    bases.forEach(function(base) {
        var item = $('<div class="selection-item" data-id="' + base.id + '"></div>');
        item.html(
            '<img src="' + base.img + '" alt="' + base.name + '" />' +
            '<div class="name">' + base.name + '</div>' +
            '<div class="price">¥' + base.price.toFixed(2) + '</div>'
        );
        item.click(function() {
            selectBase(base);
        });
        container.append(item);
    });
}

// 渲染奶油选择
function renderCreamSelection() {
    var container = $('#creamSelection');
    container.empty();
    
    creams.forEach(function(cream) {
        var item = $('<div class="selection-item" data-id="' + cream.id + '"></div>');
        item.html(
            '<img src="' + cream.img + '" alt="' + cream.name + '" />' +
            '<div class="name">' + cream.name + '</div>' +
            '<div class="price">¥' + cream.price.toFixed(2) + '</div>'
        );
        item.click(function() {
            selectCream(cream);
        });
        container.append(item);
    });
}

// 渲染装饰选择
function renderDecorationSelection(type) {
    var container = $('#decorationSelection');
    container.empty();
    
    var filteredDecorations = type && type !== 'all' 
        ? decorations.filter(function(decoration) { return decoration.type === type; })
        : decorations;
    
    filteredDecorations.forEach(function(decoration) {
        var item = $('<div class="selection-item" data-id="' + decoration.id + '"></div>');
        item.html(
            '<img src="' + decoration.img + '" alt="' + decoration.name + '" />' +
            '<div class="name">' + decoration.name + '</div>' +
            '<div class="price">¥' + decoration.price.toFixed(2) + '</div>'
        );
        item.click(function() {
            toggleDecoration(decoration);
        });
        container.append(item);
    });
}

// 选择胚体
function selectBase(base) {
    currentConfig.base = base;
    
    // 更新选中状态
    $('#baseSelection .selection-item').removeClass('selected');
    $('#baseSelection .selection-item[data-id="' + base.id + '"]').addClass('selected');
    
    // 更新预览
    updateCakePreview();
    // 更新价格
    updateTotalPrice();
}

// 选择奶油
function selectCream(cream) {
    currentConfig.cream = cream;
    
    // 更新选中状态
    $('#creamSelection .selection-item').removeClass('selected');
    $('#creamSelection .selection-item[data-id="' + cream.id + '"]').addClass('selected');
    
    // 更新预览
    updateCakePreview();
    // 更新价格
    updateTotalPrice();
}

// 切换装饰
function toggleDecoration(decoration) {
    var index = currentConfig.decorations.findIndex(function(d) { return d.id === decoration.id; });
    
    if (index > -1) {
        // 移除装饰
        currentConfig.decorations.splice(index, 1);
        $('#decorationSelection .selection-item[data-id="' + decoration.id + '"]').removeClass('selected');
    } else {
        // 添加装饰
        currentConfig.decorations.push(decoration);
        $('#decorationSelection .selection-item[data-id="' + decoration.id + '"]').addClass('selected');
    }
    
    // 更新预览
    updateCakePreview();
    // 更新价格
    updateTotalPrice();
}

// 更新蛋糕预览
function updateCakePreview() {
    // 更新胚体
    if (currentConfig.base) {
        $('#cakeBase').css('background', currentConfig.base.color || '#d4a574');
    }
    
    // 更新奶油
    if (currentConfig.cream) {
        $('#cakeCream').css('background', currentConfig.cream.color || '#fff');
    }
    
    // 更新装饰
    var decorationsContainer = $('#cakeDecorations');
    decorationsContainer.empty();
    
    currentConfig.decorations.forEach(function(decoration, index) {
        var decorationItem = $('<div class="decoration-item"></div>');
        var size = 20 + Math.random() * 20;
        var x = 50 + (Math.random() * 30 - 15);
        var y = 50 + (Math.random() * 30 - 15);
        
        decorationItem.css({
            width: size + 'px',
            height: size + 'px',
            backgroundColor: decoration.color || '#ff6b6b',
            left: x + '%',
            top: y + '%',
            transform: 'translate(-50%, -50%)'
        });
        
        decorationItem.attr('title', decoration.name);
        decorationsContainer.append(decorationItem);
    });
}

// 更新总价
function updateTotalPrice() {
    var total = 0;
    
    if (currentConfig.base) {
        total += currentConfig.base.price;
    }
    
    if (currentConfig.cream) {
        total += currentConfig.cream.price;
    }
    
    currentConfig.decorations.forEach(function(decoration) {
        total += decoration.price;
    });
    
    $('#totalPrice').text(total.toFixed(2));
}

// 重置DIY配置
function resetDiy() {
    if (confirm('确定要重置当前配置吗？')) {
        currentConfig = {
            base: null,
            cream: null,
            decorations: []
        };
        
        // 清除选中状态
        $('.selection-item').removeClass('selected');
        
        // 重置预览
        $('#cakeBase').css('background', '#d4a574');
        $('#cakeCream').css('background', '#fff');
        $('#cakeDecorations').empty();
        
        // 重置价格
        $('#totalPrice').text('0.00');
    }
}

// 保存DIY配置
function saveDiy() {
    if (!currentConfig.base || !currentConfig.cream) {
        alert('请至少选择胚体和奶油！');
        return;
    }
    
    var configName = prompt('请输入DIY蛋糕名称：');
    if (!configName) return;
    
    var data = {
        name: configName,
        baseId: currentConfig.base.id,
        creamId: currentConfig.cream.id,
        decorations: currentConfig.decorations.map(function(d) { return d.id; }),
        totalPrice: parseFloat($('#totalPrice').text())
    };
    
    $.ajax({
        url: '/diy/save',
        type: 'POST',
        contentType: 'application/json',
        data: JSON.stringify(data),
        success: function(response) {
            alert('DIY蛋糕配置保存成功！');
        },
        error: function(xhr, status, error) {
            console.error('保存配置失败:', error);
            alert('保存失败，请稍后重试！');
        }
    });
}

// 加入购物车
function addToCart() {
    if (!currentConfig.base || !currentConfig.cream) {
        alert('请至少选择胚体和奶油！');
        return;
    }
    
    var data = {
        baseId: currentConfig.base.id,
        creamId: currentConfig.cream.id,
        decorations: currentConfig.decorations.map(function(d) { return d.id; }),
        totalPrice: parseFloat($('#totalPrice').text())
    };
    
    $.ajax({
        url: '/diy/addToCart',
        type: 'POST',
        contentType: 'application/json',
        data: JSON.stringify(data),
        success: function(response) {
            alert('已加入购物车！');
            // 更新购物车数量
            getCartCount();
        },
        error: function(xhr, status, error) {
            console.error('加入购物车失败:', error);
            alert('加入购物车失败，请稍后重试！');
        }
    });
}

// 装饰类型筛选
$(document).on('click', '.type-btn', function() {
    var type = $(this).data('type');
    
    // 更新按钮状态
    $('.type-btn').removeClass('active');
    $(this).addClass('active');
    
    // 重新渲染装饰选择
    renderDecorationSelection(type);
    
    // 重新应用选中状态
    currentConfig.decorations.forEach(function(decoration) {
        $('#decorationSelection .selection-item[data-id="' + decoration.id + '"]').addClass('selected');
    });
});
