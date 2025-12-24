// 主题切换逻辑
(function($) {
    $(document).ready(function() {
        // 获取当前日期
        var now = new Date();
        var month = now.getMonth() + 1;
        var day = now.getDate();
        
        // 根据节日/季节设置主题
        var theme = 'default';
        
        // 圣诞节主题 (12月24-26日)
        if (month === 12 && day >= 24 && day <= 26) {
            theme = 'christmas';
        }
        // 春季主题 (3-5月)
        else if (month >= 3 && month <= 5) {
            theme = 'spring';
        }
        // 夏季主题 (6-8月)
        else if (month >= 6 && month <= 8) {
            theme = 'summer';
        }
        // 秋季主题 (9-11月)
        else if (month >= 9 && month <= 11) {
            theme = 'autumn';
        }
        // 冬季主题 (12-2月)
        else if (month === 12 || month <= 2) {
            theme = 'winter';
        }
        
        // 应用主题
        applyTheme(theme);
    });
    
    // 应用主题
    function applyTheme(theme) {
        // 移除所有主题类
        $('body').removeClass('theme-christmas theme-spring theme-summer theme-autumn theme-winter');
        // 添加当前主题类
        $('body').addClass('theme-' + theme);
        
        // 根据主题设置不同的背景和效果
        switch(theme) {
            case 'christmas':
                // 添加雪花效果
                addSnowEffect();
                // 设置背景颜色
                $('body').css('background-color', '#f5f5f5');
                break;
            case 'spring':
                // 添加花海背景渐变
                $('body').css('background', 'linear-gradient(to bottom, #e6f7ff 0%, #f0fff0 100%)');
                break;
            case 'summer':
                // 设置夏日背景
                $('body').css('background-color', '#fefefe');
                break;
            case 'autumn':
                // 设置秋日背景
                $('body').css('background-color', '#f9f9f9');
                break;
            case 'winter':
                // 添加雪花效果
                addSnowEffect();
                // 设置冬日背景
                $('body').css('background-color', '#f0f0f0');
                break;
            default:
                // 默认背景
                $('body').css('background-color', '#ffffff');
        }
    }
    
    // 添加雪花效果
    function addSnowEffect() {
        // 检查是否已经存在雪花容器
        if ($('#snow-container').length) {
            return;
        }
        
        // 创建雪花容器
        var snowContainer = $('<div id="snow-container"></div>');
        snowContainer.css({
            'position': 'fixed',
            'top': '0',
            'left': '0',
            'width': '100%',
            'height': '100%',
            'pointer-events': 'none',
            'z-index': '9999'
        });
        
        // 创建雪花
        for (var i = 0; i < 50; i++) {
            var snowflake = $('<div class="snowflake"></div>');
            snowflake.css({
                'position': 'absolute',
                'width': '10px',
                'height': '10px',
                'background': 'white',
                'border-radius': '50%',
                'opacity': '0.8',
                'left': Math.random() * 100 + '%',
                'top': Math.random() * 100 + '%',
                'animation': 'snowfall 10s linear infinite',
                'animation-delay': Math.random() * 10 + 's'
            });
            snowContainer.append(snowflake);
        }
        
        // 添加雪花动画
        var style = $('<style>')
        .text('@keyframes snowfall { from { transform: translateY(-10px) rotate(0deg); } to { transform: translateY(100vh) rotate(360deg); } }')
        .appendTo('head');
        
        // 添加到页面
        $('body').append(snowContainer);
    }
})(jQuery);