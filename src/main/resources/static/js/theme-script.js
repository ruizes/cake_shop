/**
 * 节日主题切换脚本
 * 实现主题动态切换和节日特效动画
 */

class ThemeManager {
    constructor() {
        this.currentTheme = null;
        this.specialEffects = null;
        this.isInitialized = false;
    }

    /**
     * 初始化主题系统
     */
    init() {
        if (this.isInitialized) return;
        
        // 获取当前主题（从HTML元素的data-theme属性）
        const themeElement = document.getElementById('theme-container');
        if (themeElement && themeElement.dataset.theme) {
            this.currentTheme = themeElement.dataset.theme;
            this.applyTheme(this.currentTheme);
        }
        
        this.isInitialized = true;
        console.log('主题系统初始化完成，当前主题:', this.currentTheme);
    }

    /**
     * 应用指定主题
     */
    applyTheme(themeCode) {
        if (!themeCode) {
            console.warn('未指定主题代码');
            return;
        }

        // 移除所有主题类
        const themeContainer = document.getElementById('theme-container');
        if (!themeContainer) {
            console.warn('未找到主题容器元素');
            return;
        }

        // 移除所有主题相关的CSS类
        const themeClasses = [
            'theme-default', 'theme-spring', 'theme-summer', 'theme-autumn', 
            'theme-winter', 'theme-spring_festival', 'theme-valentine', 
            'theme-mid_autumn', 'theme-christmas', 'theme-halloween', 'theme-new_year'
        ];

        themeClasses.forEach(cls => {
            themeContainer.classList.remove(cls);
        });

        // 添加新主题类
        const themeClass = `theme-${themeCode}`;
        themeContainer.classList.add(themeClass);
        
        // 更新当前主题
        this.currentTheme = themeCode;
        themeContainer.dataset.theme = themeCode;
        
        // 应用主题特效
        this.applySpecialEffects(themeCode);
        
        console.log('主题已切换:', themeCode);
    }

    /**
     * 应用主题特效
     */
    applySpecialEffects(themeCode) {
        // 清理之前的特效
        this.clearSpecialEffects();
        
        // 根据主题应用不同的特效
        switch (themeCode) {
            case 'christmas':
                this.createSnowflakes();
                break;
            case 'spring':
                this.createFlowerPetals();
                break;
            case 'spring_festival':
                this.createFireworks();
                break;
            case 'valentine':
                this.createHearts();
                break;
            case 'mid_autumn':
                this.createMoonEffect();
                break;
            case 'halloween':
                this.createBats();
                break;
            case 'new_year':
                this.createConfetti();
                break;
            case 'winter':
                this.createSnowflakes();
                break;
            default:
                // 其他主题可以添加相应的特效
                break;
        }
    }

    /**
     * 创建雪花特效
     */
    createSnowflakes() {
        const container = document.getElementById('theme-container');
        if (!container) return;

        const snowflakeCount = 50;
        
        for (let i = 0; i < snowflakeCount; i++) {
            const snowflake = document.createElement('div');
            snowflake.className = 'snowflake';
            snowflake.style.cssText = `
                position: fixed;
                top: -10px;
                left: ${Math.random() * 100}%;
                color: white;
                font-size: ${Math.random() * 10 + 5}px;
                opacity: ${Math.random() * 0.8 + 0.2};
                animation: fall ${Math.random() * 10 + 10}s linear infinite;
                animation-delay: ${Math.random() * 5}s;
                pointer-events: none;
                z-index: 9999;
            `;
            snowflake.textContent = '❄';
            container.appendChild(snowflake);
        }

        // 添加雪花飘落动画
        this.addAnimationStyle('fall', `
            to {
                transform: translateY(100vh) rotate(360deg);
                opacity: 0;
            }
        `);
    }

    /**
     * 创建花瓣特效
     */
    createFlowerPetals() {
        const container = document.getElementById('theme-container');
        if (!container) return;

        const petalCount = 40;
        const petals = ['🌸', '🌺', '🌼', '💐', '🌻'];
        
        for (let i = 0; i < petalCount; i++) {
            const petal = document.createElement('div');
            petal.className = 'flower-petal';
            petal.style.cssText = `
                position: fixed;
                top: -10px;
                left: ${Math.random() * 100}%;
                color: ${this.getRandomPastelColor()};
                font-size: ${Math.random() * 15 + 10}px;
                opacity: ${Math.random() * 0.7 + 0.3};
                animation: floatDown ${Math.random() * 15 + 15}s linear infinite;
                animation-delay: ${Math.random() * 5}s;
                pointer-events: none;
                z-index: 9999;
            `;
            petal.textContent = petals[Math.floor(Math.random() * petals.length)];
            container.appendChild(petal);
        }

        // 添加花瓣飘落动画
        this.addAnimationStyle('floatDown', `
            to {
                transform: translateY(100vh) translateX(${Math.random() * 100 - 50}px) rotate(720deg);
                opacity: 0;
            }
        `);
    }

    /**
     * 创建爱心特效
     */
    createHearts() {
        const container = document.getElementById('theme-container');
        if (!container) return;

        const heartCount = 30;
        
        for (let i = 0; i < heartCount; i++) {
            const heart = document.createElement('div');
            heart.className = 'heart';
            heart.style.cssText = `
                position: fixed;
                top: -10px;
                left: ${Math.random() * 100}%;
                color: #ff69b4;
                font-size: ${Math.random() * 12 + 8}px;
                opacity: ${Math.random() * 0.8 + 0.2};
                animation: heartFloat ${Math.random() * 12 + 12}s ease-in-out infinite;
                animation-delay: ${Math.random() * 5}s;
                pointer-events: none;
                z-index: 9999;
            `;
            heart.textContent = '❤️';
            container.appendChild(heart);
        }

        // 添加爱心浮动动画
        this.addAnimationStyle('heartFloat', `
            0% {
                transform: translateY(0) translateX(0) scale(1);
                opacity: 0.2;
            }
            50% {
                transform: translateY(50vh) translateX(${Math.random() * 100 - 50}px) scale(1.2);
                opacity: 0.8;
            }
            100% {
                transform: translateY(100vh) translateX(${Math.random() * 200 - 100}px) scale(0.8);
                opacity: 0;
            }
        `);
    }

    /**
     * 创建烟花特效
     */
    createFireworks() {
        const container = document.getElementById('theme-container');
        if (!container) return;

        // 定时触发烟花效果
        this.specialEffects = setInterval(() => {
            const firework = document.createElement('div');
            firework.className = 'firework';
            firework.style.cssText = `
                position: fixed;
                top: ${Math.random() * 60 + 20}%;
                left: ${Math.random() * 80 + 10}%;
                width: 200px;
                height: 200px;
                border-radius: 50%;
                background: radial-gradient(circle, #ffd700 0%, #ff6347 50%, transparent 70%);
                opacity: 0;
                pointer-events: none;
                z-index: 9999;
                transform: scale(0);
            `;
            container.appendChild(firework);

            // 播放爆炸动画
            setTimeout(() => {
                firework.style.transition = 'all 1s ease-out';
                firework.style.opacity = '0.8';
                firework.style.transform = 'scale(1)';
            }, 10);

            // 移除烟花元素
            setTimeout(() => {
                firework.remove();
            }, 1500);
        }, 2000);
    }

    /**
     * 创建月亮特效
     */
    createMoonEffect() {
        const container = document.getElementById('theme-container');
        if (!container) return;

        const moon = document.createElement('div');
        moon.className = 'moon';
        moon.style.cssText = `
            position: fixed;
            top: 50px;
            right: 50px;
            width: 100px;
            height: 100px;
            border-radius: 50%;
            background: radial-gradient(circle, #fffacd 0%, #ffd700 70%, transparent 100%);
            box-shadow: 0 0 50px #ffd700, 0 0 100px #ffd700;
            opacity: 0.8;
            pointer-events: none;
            z-index: 9998;
            animation: moonGlow 4s ease-in-out infinite;
        `;
        container.appendChild(moon);

        // 添加月亮闪烁动画
        this.addAnimationStyle('moonGlow', `
            0%, 100% {
                opacity: 0.6;
                transform: scale(1);
            }
            50% {
                opacity: 1;
                transform: scale(1.05);
            }
        `);
    }

    /**
     * 创建蝙蝠特效
     */
    createBats() {
        const container = document.getElementById('theme-container');
        if (!container) return;

        const batCount = 8;
        
        for (let i = 0; i < batCount; i++) {
            const bat = document.createElement('div');
            bat.className = 'bat';
            bat.style.cssText = `
                position: fixed;
                top: ${Math.random() * 30 + 20}%;
                left: -50px;
                color: #333;
                font-size: ${Math.random() * 20 + 15}px;
                opacity: ${Math.random() * 0.6 + 0.4};
                animation: batFly ${Math.random() * 10 + 15}s linear infinite;
                animation-delay: ${Math.random() * 5}s;
                pointer-events: none;
                z-index: 9999;
            `;
            bat.textContent = '🦇';
            container.appendChild(bat);
        }

        // 添加蝙蝠飞行动画
        this.addAnimationStyle('batFly', `
            0% {
                transform: translateX(-50px) translateY(0) rotate(0deg);
            }
            25% {
                transform: translateX(30vw) translateY(-50px) rotate(-10deg);
            }
            50% {
                transform: translateX(60vw) translateY(0) rotate(0deg);
            }
            75% {
                transform: translateX(90vw) translateY(-30px) rotate(10deg);
            }
            100% {
                transform: translateX(110vw) translateY(0) rotate(0deg);
            }
        `);
    }

    /**
     * 创建彩花特效
     */
    createConfetti() {
        const container = document.getElementById('theme-container');
        if (!container) return;

        const confettiCount = 60;
        const colors = ['#ff0000', '#00ff00', '#0000ff', '#ffff00', '#ff00ff', '#00ffff'];
        
        for (let i = 0; i < confettiCount; i++) {
            const confetti = document.createElement('div');
            confetti.className = 'confetti';
            confetti.style.cssText = `
                position: fixed;
                top: -10px;
                left: ${Math.random() * 100}%;
                width: ${Math.random() * 8 + 4}px;
                height: ${Math.random() * 15 + 10}px;
                background-color: ${colors[Math.floor(Math.random() * colors.length)]};
                opacity: ${Math.random() * 0.8 + 0.2};
                animation: confettiFall ${Math.random() * 8 + 8}s linear infinite;
                animation-delay: ${Math.random() * 5}s;
                pointer-events: none;
                z-index: 9999;
                transform: rotate(${Math.random() * 360}deg);
            `;
            container.appendChild(confetti);
        }

        // 添加彩花飘落动画
        this.addAnimationStyle('confettiFall', `
            to {
                transform: translateY(100vh) rotate(${Math.random() * 720}deg);
                opacity: 0;
            }
        `);
    }

    /**
     * 获取随机柔和颜色
     */
    getRandomPastelColor() {
        const colors = ['#ffb6c1', '#ffc0cb', '#ffdab9', '#ffe4b5', '#f0e68c', '#98fb98'];
        return colors[Math.floor(Math.random() * colors.length)];
    }

    /**
     * 添加动画样式
     */
    addAnimationStyle(name, keyframes) {
        // 检查动画是否已存在
        if (document.querySelector(`style[data-animation="${name}"]`)) {
            return;
        }

        const style = document.createElement('style');
        style.setAttribute('data-animation', name);
        style.textContent = `
            @keyframes ${name} {
                ${keyframes}
            }
        `;
        document.head.appendChild(style);
    }

    /**
     * 清理特效
     */
    clearSpecialEffects() {
        // 清除定时特效
        if (this.specialEffects) {
            clearInterval(this.specialEffects);
            this.specialEffects = null;
        }

        // 移除特效元素
        const特效Elements = document.querySelectorAll('.snowflake, .flower-petal, .heart, .firework, .moon, .bat, .confetti');
        特效Elements.forEach(el => el.remove());
    }

    /**
     * 获取当前主题
     */
    getCurrentTheme() {
        return this.currentTheme;
    }

    /**
     * 切换到随机主题（用于测试）
     */
    switchToRandomTheme() {
        const themes = [
            'default', 'spring', 'summer', 'autumn', 'winter',
            'spring_festival', 'valentine', 'mid_autumn', 'christmas',
            'halloween', 'new_year'
        ];
        const randomTheme = themes[Math.floor(Math.random() * themes.length)];
        this.applyTheme(randomTheme);
        return randomTheme;
    }
}

// 全局主题管理器实例
const themeManager = new ThemeManager();

// 页面加载完成后初始化主题系统
document.addEventListener('DOMContentLoaded', () => {
    themeManager.init();
    
    // 添加轮播图初始化
    initSlider();
});

/**
 * 初始化轮播图
 */
function initSlider() {
    // 检查wmuSlider是否已加载
    if (typeof jQuery !== 'undefined' && jQuery.fn.wmuSlider) {
        jQuery('.wmuSlider').wmuSlider({
            animation: 'fade',
            animationDuration: 800,
            slideshow: true,
            slideshowSpeed: 5000,
            slideToStart: 0,
            navigationControl: true,
            paginationControl: true,
            previousText: '上一张',
            nextText: '下一张',
            touch: true
        });
        console.log('轮播图初始化完成');
    } else {
        console.warn('wmuSlider库未加载，轮播图功能将无法正常工作');
        // 如果没有wmuSlider，尝试使用简单的轮播实现
        initSimpleSlider();
    }
}

/**
 * 简单轮播图实现（备用方案）
 */
function initSimpleSlider() {
    const slider = document.querySelector('.wmuSlider');
    if (!slider) return;

    const slides = slider.querySelectorAll('.wmuSliderWrapper article');
    if (slides.length <= 1) return;

    let currentSlide = 0;
    
    // 显示第一张，隐藏其他
    slides.forEach((slide, index) => {
        slide.style.display = index === 0 ? 'block' : 'none';
        slide.style.transition = 'opacity 0.8s ease';
    });

    // 自动轮播
    setInterval(() => {
        slides[currentSlide].style.opacity = '0';
        
        setTimeout(() => {
            slides[currentSlide].style.display = 'none';
            currentSlide = (currentSlide + 1) % slides.length;
            slides[currentSlide].style.display = 'block';
            slides[currentSlide].style.opacity = '1';
        }, 800);
    }, 5000);
    
    console.log('简单轮播图初始化完成');
}

// 导出主题管理器供外部使用
if (typeof module !== 'undefined' && module.exports) {
    module.exports = themeManager;
} else if (typeof window !== 'undefined') {
    window.themeManager = themeManager;
}