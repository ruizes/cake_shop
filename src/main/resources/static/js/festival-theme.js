// 节日主题切换功能
$(document).ready(function() {
    // 检测当前节日
    function detectFestival() {
        const now = new Date();
        const month = now.getMonth() + 1; // 1-12
        const day = now.getDate();
        
        // 圣诞节（12月24日-12月25日）
        if (month === 12 && (day === 24 || day === 25)) {
            return 'christmas';
        }
        // 春季（3月-5月）
        if (month >= 3 && month <= 5) {
            return 'spring';
        }
        // 夏季（6月-8月）
        if (month >= 6 && month <= 8) {
            return 'summer';
        }
        // 秋季（9月-11月）
        if (month >= 9 && month <= 11) {
            return 'autumn';
        }
        // 冬季（1月-2月，12月其他时间）
        return 'winter';
    }
    
    // 应用主题
    function applyTheme(theme) {
        // 移除所有主题类
        $('body').removeClass('christmas-theme spring-theme summer-theme autumn-theme winter-theme festival-theme');
        
        // 添加当前主题类
        $('body').addClass('festival-theme');
        if (theme) {
            $('body').addClass(theme + '-theme');
        }
        
        // 添加主题动画
        addThemeAnimation(theme);
    }
    
    // 添加主题动画效果
    function addThemeAnimation(theme) {
        // 清除现有动画
        $('.theme-animation').remove();
        
        // 根据主题添加不同的动画
        if (theme === 'christmas') {
            createSnowflakes();
        } else if (theme === 'spring') {
            createPetals();
        }
    }
    
    // 创建雪花效果
    function createSnowflakes() {
        const container = $('body');
        const snowflakeCount = 50;
        
        for (let i = 0; i < snowflakeCount; i++) {
            const snowflake = $('<div class="snowflake theme-animation"></div>');
            snowflake.css({
                left: Math.random() * 100 + '%',
                top: -100 + 'px',
                animationDuration: (Math.random() * 5 + 5) + 's',
                animationDelay: Math.random() * 2 + 's',
                transform: 'scale(' + (Math.random() * 0.5 + 0.5) + ')'
            });
            container.append(snowflake);
        }
    }
    
    // 创建花瓣效果
    function createPetals() {
        const container = $('body');
        const petalCount = 30;
        
        for (let i = 0; i < petalCount; i++) {
            const petal = $('<div class="petal theme-animation"></div>');
            petal.css({
                left: Math.random() * 100 + '%',
                top: -100 + 'px',
                animationDuration: (Math.random() * 4 + 4) + 's',
                animationDelay: Math.random() * 2 + 's',
                transform: 'scale(' + (Math.random() * 0.5 + 0.5) + ')',
                backgroundColor: getRandomPetalColor()
            });
            container.append(petal);
        }
    }
    
    // 随机花瓣颜色
    function getRandomPetalColor() {
        const colors = ['#e91e63', '#f06292', '#ba68c8', '#9c27b0', '#673ab7', '#3f51b5', '#2196f3'];
        return colors[Math.floor(Math.random() * colors.length)];
    }
    
    // 初始化主题
    const currentTheme = detectFestival();
    applyTheme(currentTheme);
    
    // 轮播图增强
    $('.example1').wmuSlider({
        animation: 'fade',
        duration: 800,
        slideshow: true,
        slideshowSpeed: 5000,
        controlNavigation: true,
        pagination: true
    });
    
    // 主题切换测试按钮（可选）
    if (window.location.hostname === 'localhost' || window.location.hostname === '127.0.0.1') {
        const themeSwitcher = $('<div style="position: fixed; bottom: 20px; right: 20px; z-index: 9999;"></div>');
        themeSwitcher.append('<button id="switchToChristmas" style="padding: 5px 10px; margin: 5px; background: #c8102e; color: white; border: none; border-radius: 3px;">圣诞主题</button>');
        themeSwitcher.append('<button id="switchToSpring" style="padding: 5px 10px; margin: 5px; background: #2e7d32; color: white; border: none; border-radius: 3px;">春季主题</button>');
        themeSwitcher.append('<button id="switchToDefault" style="padding: 5px 10px; margin: 5px; background: #555; color: white; border: none; border-radius: 3px;">默认主题</button>');
        $('body').append(themeSwitcher);
        
        $('#switchToChristmas').click(function() {
            applyTheme('christmas');
        });
        
        $('#switchToSpring').click(function() {
            applyTheme('spring');
        });
        
        $('#switchToDefault').click(function() {
            applyTheme('');
        });
    }
});