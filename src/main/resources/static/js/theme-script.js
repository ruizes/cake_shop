/**
 * 节日主题切换和动态效果脚本
 * 实现根据节日/季节自动切换主题，并添加相应的动态效果
 */

class ThemeManager {
    constructor() {
        this.currentTheme = null;
        this.effects = {
            'CHRISTMAS': this.createSnowEffect,
            'SPRING': this.createFlowerEffect,
            'SUMMER': this.createWaveEffect,
            'AUTUMN': this.createLeafEffect,
            'VALENTINE': this.createHeartEffect,
            'HALLOWEEN': this.createPumpkinEffect,
            'MID_AUTUMN': this.createMoonEffect,
            'NEW_YEAR': this.createFireworkEffect
        };
    }

    /**
     * 初始化主题
     */
    init() {
        this.detectTheme();
        this.applyTheme();
        this.setupThemeChangeListeners();
        this.startAutoRefresh();
    }

    /**
     * 检测当前主题
     */
    detectTheme() {
        // 从页面数据中获取当前主题
        const themeData = document.getElementById('theme-data');
        if (themeData) {
            this.currentTheme = {
                code: themeData.dataset.themeCode,
                name: themeData.dataset.themeName,
                description: themeData.dataset.themeDescription
            };
        }
    }

    /**
     * 应用主题
     */
    applyTheme() {
        if (!this.currentTheme) return;

        // 移除所有主题类
        document.body.className = document.body.className.replace(/theme-\w+/g, '');
        
        // 添加当前主题类
        document.body.classList.add(`theme-${this.currentTheme.code.toLowerCase()}`);
        
        // 添加主题效果
        this.removeAllEffects();
        const effectFunction = this.effects[this.currentTheme.code];
        if (effectFunction) {
            effectFunction.call(this);
        }

        // 更新主题信息显示
        this.updateThemeInfo();
    }

    /**
     * 创建雪花飘落效果（圣诞节）
     */
    createSnowEffect() {
        const container = document.createElement('div');
        container.className = 'snow-container';
        container.style.cssText = 'position: fixed; top: 0; left: 0; width: 100%; height: 100%; pointer-events: none; z-index: 9999;';
        
        // 创建雪花
        for (let i = 0; i < 50; i++) {
            const snowflake = document.createElement('div');
            snowflake.className = 'snowflake';
            snowflake.style.cssText = `
                position: absolute;
                width: ${Math.random() * 8 + 2}px;
                height: ${Math.random() * 8 + 2}px;
                background: white;
                border-radius: 50%;
                left: ${Math.random() * 100}%;
                top: -10px;
                animation: fall ${Math.random() * 3 + 2}s linear infinite;
                animation-delay: ${Math.random() * 2}s;
                opacity: ${Math.random() * 0.7 + 0.3};
            `;
            container.appendChild(snowflake);
        }
        
        document.body.appendChild(container);

        // 添加雪花动画样式
        this.addAnimationStyle('snowfall', `
            @keyframes fall {
                to {
                    transform: translateY(100vh) rotate(360deg);
                    opacity: 0;
                }
            }
        `);
    }

    /**
     * 创建花瓣飘落效果（春季）
     */
    createFlowerEffect() {
        const container = document.createElement('div');
        container.className = 'flower-container';
        container.style.cssText = 'position: fixed; top: 0; left: 0; width: 100%; height: 100%; pointer-events: none; z-index: 9999;';
        
        const colors = ['#ff69b4', '#ffb6c1', '#ffc0cb', '#dda0dd', '#98fb98'];
        
        for (let i = 0; i < 30; i++) {
            const petal = document.createElement('div');
            petal.className = 'petal';
            petal.style.cssText = `
                position: absolute;
                width: 12px;
                height: 12px;
                background: ${colors[Math.floor(Math.random() * colors.length)]};
                border-radius: 50% 0;
                left: ${Math.random() * 100}%;
                top: -15px;
                animation: float ${Math.random() * 4 + 3}s ease-in-out infinite;
                animation-delay: ${Math.random() * 2}s;
                opacity: ${Math.random() * 0.6 + 0.4};
            `;
            container.appendChild(petal);
        }
        
        document.body.appendChild(container);

        this.addAnimationStyle('flowerfall', `
            @keyframes float {
                0% {
                    transform: translateY(0) rotate(0deg);
                    opacity: 0;
                }
                10% {
                    opacity: 0.6;
                }
                90% {
                    opacity: 0.6;
                }
                100% {
                    transform: translateY(100vh) rotate(720deg);
                    opacity: 0;
                }
            }
        `);
    }

    /**
     * 创建波浪效果（夏季）
     */
    createWaveEffect() {
        const container = document.createElement('div');
        container.className = 'wave-container';
        container.style.cssText = 'position: fixed; bottom: 0; left: 0; width: 100%; height: 200px; pointer-events: none; z-index: 9998; overflow: hidden;';
        
        for (let i = 0; i < 3; i++) {
            const wave = document.createElement('div');
            wave.className = 'wave';
            wave.style.cssText = `
                position: absolute;
                bottom: 0;
                left: 0;
                width: 200%;
                height: 100px;
                background: linear-gradient(180deg, rgba(135, 206, 250, 0.3) 0%, rgba(173, 216, 230, 0.1) 100%);
                border-radius: 45%;
                animation: wave ${Math.random() * 5 + 10}s linear infinite;
                animation-delay: ${i * 2}s;
            `;
            container.appendChild(wave);
        }
        
        document.body.appendChild(container);

        this.addAnimationStyle('wavemotion', `
            @keyframes wave {
                0% {
                    transform: translateX(0) translateY(0);
                }
                50% {
                    transform: translateX(-25%) translateY(-20px);
                }
                100% {
                    transform: translateX(-50%) translateY(0);
                }
            }
        `);
    }

    /**
     * 创建落叶效果（秋季）
     */
    createLeafEffect() {
        const container = document.createElement('div');
        container.className = 'leaf-container';
        container.style.cssText = 'position: fixed; top: 0; left: 0; width: 100%; height: 100%; pointer-events: none; z-index: 9999;';
        
        const colors = ['#ff6347', '#ff8c00', '#ffa500', '#ffd700', '#daa520'];
        
        for (let i = 0; i < 25; i++) {
            const leaf = document.createElement('div');
            leaf.className = 'leaf';
            leaf.style.cssText = `
                position: absolute;
                width: 20px;
                height: 20px;
                background: ${colors[Math.floor(Math.random() * colors.length)]};
                border-radius: 0 100%;
                left: ${Math.random() * 100}%;
                top: -20px;
                animation: leafFall ${Math.random() * 5 + 4}s ease-in-out infinite;
                animation-delay: ${Math.random() * 3}s;
                opacity: ${Math.random() * 0.7 + 0.3};
            `;
            container.appendChild(leaf);
        }
        
        document.body.appendChild(container);

        this.addAnimationStyle('leaffall', `
            @keyframes leafFall {
                0% {
                    transform: translateY(0) rotate(0deg);
                    opacity: 0;
                }
                10% {
                    opacity: 0.7;
                }
                90% {
                    opacity: 0.7;
                }
                100% {
                    transform: translateY(100vh) rotate(1080deg);
                    opacity: 0;
                }
            }
        `);
    }

    /**
     * 创建爱心效果（情人节）
     */
    createHeartEffect() {
        const container = document.createElement('div');
        container.className = 'heart-container';
        container.style.cssText = 'position: fixed; top: 0; left: 0; width: 100%; height: 100%; pointer-events: none; z-index: 9999;';
        
        for (let i = 0; i < 20; i++) {
            const heart = document.createElement('div');
            heart.className = 'heart';
            heart.style.cssText = `
                position: absolute;
                width: 15px;
                height: 15px;
                left: ${Math.random() * 100}%;
                top: -20px;
                animation: heartFloat ${Math.random() * 4 + 3}s ease-in-out infinite;
                animation-delay: ${Math.random() * 2}s;
                opacity: ${Math.random() * 0.8 + 0.2};
            `;
            
            // 心形样式
            heart.innerHTML = `
                <svg width="15" height="15" viewBox="0 0 32 29.6">
                    <path d="M23.6,0c-3.4,0-6.3,2.7-7.6,5.6C14.7,2.7,11.8,0,8.4,0C3.8,0,0,3.8,0,8.4c0,9.4,9.5,11.9,16,21.2 c6.1-9.3,16-12.1,16-21.2C32,3.8,28.2,0,23.6,0z" fill="#ff69b4"/>
                </svg>
            `;
            
            container.appendChild(heart);
        }
        
        document.body.appendChild(container);

        this.addAnimationStyle('heartfloat', `
            @keyframes heartFloat {
                0% {
                    transform: translateY(0) scale(0) rotate(0deg);
                    opacity: 0;
                }
                10% {
                    opacity: 0.8;
                }
                50% {
                    transform: translateY(50vh) scale(1.2) rotate(180deg);
                }
                90% {
                    opacity: 0.8;
                }
                100% {
                    transform: translateY(100vh) scale(0.5) rotate(360deg);
                    opacity: 0;
                }
            }
        `);
    }

    /**
     * 创建烟花效果（新年）
     */
    createFireworkEffect() {
        const container = document.createElement('div');
        container.className = 'firework-container';
        container.style.cssText = 'position: fixed; top: 0; left: 0; width: 100%; height: 100%; pointer-events: none; z-index: 9999;';
        document.body.appendChild(container);

        // 定时发射烟花
        setInterval(() => {
            this.createFirework(container);
        }, 2000);

        // 初始烟花
        setTimeout(() => {
            for (let i = 0; i < 3; i++) {
                setTimeout(() => this.createFirework(container), i * 500);
            }
        }, 1000);
    }

    /**
     * 创建单个烟花
     */
    createFirework(container) {
        const colors = ['#ff0000', '#00ff00', '#0000ff', '#ffff00', '#ff00ff', '#00ffff'];
        const color = colors[Math.floor(Math.random() * colors.length)];
        const x = Math.random() * window.innerWidth;
        const y = Math.random() * window.innerHeight * 0.6;
        
        const firework = document.createElement('div');
        firework.className = 'firework';
        firework.style.cssText = `
            position: absolute;
            width: 4px;
            height: 4px;
            background: ${color};
            border-radius: 50%;
            left: ${x}px;
            top: ${window.innerHeight}px;
            animation: fireworkRise 1s ease-out forwards;
        `;
        
        container.appendChild(firework);

        // 爆炸效果
        setTimeout(() => {
            this.createExplosion(container, x, y, color);
            firework.remove();
        }, 1000);
    }

    /**
     * 创建爆炸效果
     */
    createExplosion(container, x, y, color) {
        const particles = 30;
        for (let i = 0; i < particles; i++) {
            const angle = (Math.PI * 2 * i) / particles;
            const velocity = Math.random() * 300 + 100;
            const distance = Math.random() * 200 + 50;
            
            const particle = document.createElement('div');
            particle.className = 'firework-particle';
            particle.style.cssText = `
                position: absolute;
                width: 3px;
                height: 3px;
                background: ${color};
                border-radius: 50%;
                left: ${x}px;
                top: ${y}px;
                animation: fireworkExplode 1s ease-out forwards;
            `;
            
            // 爆炸动画
            const animation = particle.animate([
                { transform: 'translate(0, 0) scale(1)', opacity: 1 },
                { 
                    transform: `translate(${Math.cos(angle) * distance}px, ${Math.sin(angle) * distance}px) scale(0)`, 
                    opacity: 0 
                }
            ], {
                duration: 1000,
                easing: 'ease-out'
            });
            
            container.appendChild(particle);
            
            // 动画结束后移除粒子
            animation.onfinish = () => {
                particle.remove();
            };
        }
    }

    /**
     * 创建南瓜灯效果（万圣节）
     */
    createPumpkinEffect() {
        const container = document.createElement('div');
        container.className = 'pumpkin-container';
        container.style.cssText = 'position: fixed; bottom: 20px; right: 20px; pointer-events: none; z-index: 9999;';
        
        // 南瓜灯SVG
        container.innerHTML = `
            <svg width="80" height="100" viewBox="0 0 80 100">
                <ellipse cx="40" cy="60" rx="30" ry="35" fill="#ff8c00" stroke="#8b4513" stroke-width="2"/>
                <path d="M 40 25 Q 30 30 25 40 Q 30 35 40 35 Q 50 35 55 40 Q 50 30 40 25" fill="#8b4513"/>
                <circle cx="30" cy="55" r="3" fill="#000"/>
                <circle cx="50" cy="55" r="3" fill="#000"/>
                <path d="M 35 65 Q 40 70 45 65" stroke="#000" stroke-width="2" fill="none" stroke-linecap="round"/>
                <ellipse cx="40" cy="75" rx="8" ry="5" fill="#ff4500"/>
            </svg>
        `;
        
        document.body.appendChild(container);

        // 闪烁效果
        this.addAnimationStyle('pumpkinGlow', `
            @keyframes pumpkinGlow {
                0%, 100% {
                    filter: drop-shadow(0 0 5px #ff8c00);
                }
                50% {
                    filter: drop-shadow(0 0 20px #ff4500);
                }
            }
        `);
        
        container.style.animation = 'pumpkinGlow 2s ease-in-out infinite';
    }

    /**
     * 创建月亮效果（中秋节）
     */
    createMoonEffect() {
        const container = document.createElement('div');
        container.className = 'moon-container';
        container.style.cssText = 'position: fixed; top: 50px; right: 50px; pointer-events: none; z-index: 9999;';
        
        // 月亮和兔子
        container.innerHTML = `
            <div style="position: relative;">
                <div style="
                    width: 80px;
                    height: 80px;
                    background: radial-gradient(circle at 30% 30%, #fff, #ffd700);
                    border-radius: 50%;
                    box-shadow: 0 0 30px #ffd700;
                    animation: moonGlow 3s ease-in-out infinite;
                "></div>
                <div style="
                    position: absolute;
                    top: 20px;
                    left: 25px;
                    width: 30px;
                    height: 30px;
                    background: #fff;
                    border-radius: 50%;
                    opacity: 0.8;
                "></div>
                <!-- 兔子耳朵 -->
                <div style="
                    position: absolute;
                    top: -10px;
                    left: 30px;
                    width: 0;
                    height: 0;
                    border-left: 5px solid transparent;
                    border-right: 5px solid transparent;
                    border-bottom: 15px solid #fff;
                    transform: rotate(-20deg);
                "></div>
                <div style="
                    position: absolute;
                    top: -10px;
                    left: 45px;
                    width: 0;
                    height: 0;
                    border-left: 5px solid transparent;
                    border-right: 5px solid transparent;
                    border-bottom: 15px solid #fff;
                    transform: rotate(20deg);
                "></div>
            </div>
        `;
        
        document.body.appendChild(container);

        this.addAnimationStyle('moonGlow', `
            @keyframes moonGlow {
                0%, 100% {
                    box-shadow: 0 0 30px #ffd700;
                }
                50% {
                    box-shadow: 0 0 50px #fff;
                }
            }
        `);
    }

    /**
     * 添加动画样式
     */
    addAnimationStyle(name, css) {
        // 检查是否已存在同名样式
        const existingStyle = document.getElementById(`animation-${name}`);
        if (existingStyle) {
            existingStyle.remove();
        }
        
        const style = document.createElement('style');
        style.id = `animation-${name}`;
        style.textContent = css;
        document.head.appendChild(style);
    }

    /**
     * 移除所有效果
     */
    removeAllEffects() {
        const containers = document.querySelectorAll('.snow-container, .flower-container, .wave-container, .leaf-container, .heart-container, .firework-container, .pumpkin-container, .moon-container');
        containers.forEach(container => container.remove());
        
        // 移除动画样式
        const animationStyles = document.querySelectorAll('[id^="animation-"]');
        animationStyles.forEach(style => style.remove());
    }

    /**
     * 更新主题信息显示
     */
    updateThemeInfo() {
        const themeInfo = document.getElementById('theme-info');
        if (themeInfo && this.currentTheme) {
            themeInfo.textContent = `当前主题：${this.currentTheme.name} - ${this.currentTheme.description}`;
        }
    }

    /**
     * 设置主题变化监听器
     */
    setupThemeChangeListeners() {
        // 监听窗口大小变化，重新调整效果
        window.addEventListener('resize', () => {
            this.removeAllEffects();
            const effectFunction = this.effects[this.currentTheme.code];
            if (effectFunction) {
                effectFunction.call(this);
            }
        });
    }

    /**
     * 启动自动刷新
     */
    startAutoRefresh() {
        // 每小时检查一次主题是否需要更新
        setInterval(() => {
            this.detectTheme();
            this.applyTheme();
        }, 3600000);
    }
}

// 页面加载完成后初始化主题管理器
document.addEventListener('DOMContentLoaded', () => {
    const themeManager = new ThemeManager();
    themeManager.init();
    
    // 暴露全局变量供调试使用
    window.themeManager = themeManager;
});

// 轮播图优化脚本
document.addEventListener('DOMContentLoaded', () => {
    // 初始化轮播图
    const initSlider = () => {
        if (typeof jQuery !== 'undefined' && jQuery.fn.wmuSlider) {
            jQuery('.wmuSlider').wmuSlider({
                animation: 'fade',
                slideshow: true,
                slideshowSpeed: 5000,
                animationDuration: 800,
                prevText: '上一张',
                nextText: '下一张',
                pauseOnHover: true,
                touch: true
            });
        }
    };

    // 延迟初始化轮播图，确保DOM完全加载
    setTimeout(initSlider, 500);

    // 为轮播图添加触摸支持
    const addTouchSupport = () => {
        const slider = document.querySelector('.wmuSlider');
        if (!slider) return;

        let startX = 0;
        let endX = 0;

        slider.addEventListener('touchstart', (e) => {
            startX = e.touches[0].clientX;
        });

        slider.addEventListener('touchend', (e) => {
            endX = e.changedTouches[0].clientX;
            handleSwipe();
        });

        const handleSwipe = () => {
            const swipeThreshold = 50;
            const diff = startX - endX;

            if (Math.abs(diff) > swipeThreshold) {
                if (diff > 0) {
                    // 向左滑动，下一张
                    jQuery('.wmuSlider').wmuSlider('next');
                } else {
                    // 向右滑动，上一张
                    jQuery('.wmuSlider').wmuSlider('prev');
                }
            }
        };
    };

    addTouchSupport();

    // 优化轮播图图片加载
    const optimizeImageLoading = () => {
        const images = document.querySelectorAll('.wmuSlider li img');
        images.forEach(img => {
            // 添加懒加载支持
            if (img.getAttribute('data-src')) {
                img.src = img.getAttribute('data-src');
            }
            
            // 添加加载完成事件
            img.addEventListener('load', () => {
                img.style.opacity = '1';
            });
            
            img.style.opacity = '0';
            img.style.transition = 'opacity 0.5s ease-in-out';
        });
    };

    optimizeImageLoading();
});
