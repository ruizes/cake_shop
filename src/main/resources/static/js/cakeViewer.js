// 3D蛋糕查看器
class CakeViewer {
    constructor(containerId) {
        this.container = document.getElementById(containerId);
        this.scene = null;
        this.camera = null;
        this.renderer = null;
        this.cake = null;
        this.isDragging = false;
        this.previousMousePosition = { x: 0, y: 0 };
        this.rotationSpeed = 0.005;
        this.zoomSpeed = 0.1;
        this.minDistance = 5;
        this.maxDistance = 20;
        this.currentDistance = 10;
        
        this.init();
        this.animate();
    }
    
    init() {
        // 创建场景
        this.scene = new THREE.Scene();
        this.scene.background = new THREE.Color(0xf0f0f0);
        
        // 创建相机
        this.camera = new THREE.PerspectiveCamera(
            45,
            this.container.clientWidth / this.container.clientHeight,
            0.1,
            1000
        );
        this.camera.position.set(0, 0, this.currentDistance);
        
        // 创建渲染器
        this.renderer = new THREE.WebGLRenderer({ antialias: true });
        this.renderer.setSize(this.container.clientWidth, this.container.clientHeight);
        this.container.appendChild(this.renderer.domElement);
        
        // 添加光源
        this.addLights();
        
        // 创建蛋糕模型
        this.createCake();
        
        // 添加交互事件
        this.setupEventListeners();
        
        // 响应窗口大小变化
        window.addEventListener('resize', () => this.onWindowResize());
    }
    
    addLights() {
        // 环境光
        const ambientLight = new THREE.AmbientLight(0xffffff, 0.6);
        this.scene.add(ambientLight);
        
        // 方向光
        const directionalLight = new THREE.DirectionalLight(0xffffff, 0.8);
        directionalLight.position.set(5, 10, 7);
        this.scene.add(directionalLight);
        
        // 点光源
        const pointLight = new THREE.PointLight(0xffffff, 0.5);
        pointLight.position.set(-5, 5, -5);
        this.scene.add(pointLight);
    }
    
    createCake() {
        // 创建蛋糕组
        this.cake = new THREE.Group();
        
        // 蛋糕底座
        const baseGeometry = new THREE.CylinderGeometry(2, 2.2, 1.5, 32);
        const baseMaterial = new THREE.MeshPhongMaterial({ 
            color: 0xd4a574,
            shininess: 100
        });
        const base = new THREE.Mesh(baseGeometry, baseMaterial);
        base.position.y = -1.5;
        this.cake.add(base);
        
        // 蛋糕主体层1
        const layer1Geometry = new THREE.CylinderGeometry(1.8, 1.9, 1.2, 32);
        const layer1Material = new THREE.MeshPhongMaterial({ 
            color: 0xffb3b3,
            shininess: 80
        });
        const layer1 = new THREE.Mesh(layer1Geometry, layer1Material);
        layer1.position.y = -0.4;
        this.cake.add(layer1);
        
        // 蛋糕主体层2
        const layer2Geometry = new THREE.CylinderGeometry(1.6, 1.7, 1.2, 32);
        const layer2Material = new THREE.MeshPhongMaterial({ 
            color: 0xff9999,
            shininess: 80
        });
        const layer2 = new THREE.Mesh(layer2Geometry, layer2Material);
        layer2.position.y = 0.8;
        this.cake.add(layer2);
        
        // 蛋糕主体层3
        const layer3Geometry = new THREE.CylinderGeometry(1.4, 1.5, 1.2, 32);
        const layer3Material = new THREE.MeshPhongMaterial({ 
            color: 0xff8080,
            shininess: 80
        });
        const layer3 = new THREE.Mesh(layer3Geometry, layer3Material);
        layer3.position.y = 2.0;
        this.cake.add(layer3);
        
        // 蛋糕顶部装饰
        const toppingGeometry = new THREE.SphereGeometry(0.8, 32, 32);
        const toppingMaterial = new THREE.MeshPhongMaterial({ 
            color: 0xff6666,
            shininess: 100
        });
        const topping = new THREE.Mesh(toppingGeometry, toppingMaterial);
        topping.position.y = 3.2;
        this.cake.add(topping);
        
        // 添加装饰球
        for (let i = 0; i < 8; i++) {
            const decorationGeometry = new THREE.SphereGeometry(0.15, 16, 16);
            const decorationMaterial = new THREE.MeshPhongMaterial({ 
                color: Math.random() * 0xffffff,
                shininess: 100
            });
            const decoration = new THREE.Mesh(decorationGeometry, decorationMaterial);
            const angle = (i / 8) * Math.PI * 2;
            decoration.position.x = Math.cos(angle) * 1.5;
            decoration.position.z = Math.sin(angle) * 1.5;
            decoration.position.y = 2.5;
            this.cake.add(decoration);
        }
        
        this.scene.add(this.cake);
    }
    
    setupEventListeners() {
        // 鼠标事件
        this.renderer.domElement.addEventListener('mousedown', (event) => this.onMouseDown(event));
        this.renderer.domElement.addEventListener('mousemove', (event) => this.onMouseMove(event));
        this.renderer.domElement.addEventListener('mouseup', () => this.onMouseUp());
        this.renderer.domElement.addEventListener('mouseleave', () => this.onMouseUp());
        
        // 滚轮缩放
        this.renderer.domElement.addEventListener('wheel', (event) => this.onWheel(event));
    }
    
    onMouseDown(event) {
        this.isDragging = true;
        this.previousMousePosition = {
            x: event.clientX,
            y: event.clientY
        };
    }
    
    onMouseMove(event) {
        if (this.isDragging) {
            const deltaMove = {
                x: event.clientX - this.previousMousePosition.x,
                y: event.clientY - this.previousMousePosition.y
            };
            
            this.cake.rotation.y += deltaMove.x * this.rotationSpeed;
            this.cake.rotation.x += deltaMove.y * this.rotationSpeed;
            
            // 限制X轴旋转角度
            this.cake.rotation.x = Math.max(-Math.PI / 4, Math.min(Math.PI / 4, this.cake.rotation.x));
        }
        
        this.previousMousePosition = {
            x: event.clientX,
            y: event.clientY
        };
    }
    
    onMouseUp() {
        this.isDragging = false;
    }
    
    onWheel(event) {
        event.preventDefault();
        
        const delta = event.deltaY > 0 ? 1 : -1;
        this.currentDistance += delta * this.zoomSpeed;
        this.currentDistance = Math.max(this.minDistance, Math.min(this.maxDistance, this.currentDistance));
        
        this.camera.position.z = this.currentDistance;
    }
    
    onWindowResize() {
        this.camera.aspect = this.container.clientWidth / this.container.clientHeight;
        this.camera.updateProjectionMatrix();
        this.renderer.setSize(this.container.clientWidth, this.container.clientHeight);
    }
    
    animate() {
        requestAnimationFrame(() => this.animate());
        this.renderer.render(this.scene, this.camera);
    }
}

// 初始化3D查看器
function initCakeViewer() {
    const container = document.getElementById('cake-3d-viewer');
    if (container) {
        new CakeViewer('cake-3d-viewer');
    }
}