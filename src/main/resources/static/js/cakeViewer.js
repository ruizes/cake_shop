// 3D蛋糕查看器
function initCakeViewer(containerId, modelUrl) {
    // 获取容器
    const container = document.getElementById(containerId);
    if (!container) {
        console.error('Container not found:', containerId);
        return null;
    }

    // 创建场景
    const scene = new THREE.Scene();
    scene.background = new THREE.Color(0xf5f5f5);

    // 创建相机
    const camera = new THREE.PerspectiveCamera(
        45,
        container.clientWidth / container.clientHeight,
        0.1,
        1000
    );
    camera.position.z = 5;

    // 创建渲染器
    const renderer = new THREE.WebGLRenderer({ antialias: true });
    renderer.setSize(container.clientWidth, container.clientHeight);
    renderer.shadowMap.enabled = true;
    container.appendChild(renderer.domElement);

    // 添加光源
    const ambientLight = new THREE.AmbientLight(0xffffff, 0.6);
    scene.add(ambientLight);

    const directionalLight = new THREE.DirectionalLight(0xffffff, 0.8);
    directionalLight.position.set(5, 5, 5);
    directionalLight.castShadow = true;
    scene.add(directionalLight);

    const pointLight = new THREE.PointLight(0xffffff, 0.5);
    pointLight.position.set(-5, 3, -5);
    scene.add(pointLight);

    // 创建立方体蛋糕模型（作为示例）
    let cakeModel;
    const geometry = new THREE.SphereGeometry(1.5, 32, 32);
    const material = new THREE.MeshPhongMaterial({
        color: 0xff6b6b,
        shininess: 100,
        specular: 0x333333
    });
    cakeModel = new THREE.Mesh(geometry, material);
    cakeModel.castShadow = true;
    cakeModel.receiveShadow = true;
    scene.add(cakeModel);

    // 添加蛋糕顶部装饰
    const decorationGeometry = new THREE.SphereGeometry(0.3, 16, 16);
    const decorationMaterial = new THREE.MeshPhongMaterial({
        color: 0xffffff,
        shininess: 100
    });
    const decoration = new THREE.Mesh(decorationGeometry, decorationMaterial);
    decoration.position.y = 1.8;
    scene.add(decoration);

    // 添加底部平台
    const platformGeometry = new THREE.CylinderGeometry(2, 2, 0.2, 32);
    const platformMaterial = new THREE.MeshPhongMaterial({
        color: 0xdddddd,
        shininess: 50
    });
    const platform = new THREE.Mesh(platformGeometry, platformMaterial);
    platform.position.y = -1.6;
    platform.receiveShadow = true;
    scene.add(platform);

    // 交互控制
    let isDragging = false;
    let previousMousePosition = { x: 0, y: 0 };
    let autoRotate = true;

    // 鼠标事件
    container.addEventListener('mousedown', (e) => {
        isDragging = true;
        autoRotate = false;
    });

    container.addEventListener('mousemove', (e) => {
        if (isDragging && cakeModel) {
            const deltaMove = {
                x: e.offsetX - previousMousePosition.x,
                y: e.offsetY - previousMousePosition.y
            };

            cakeModel.rotation.y += deltaMove.x * 0.01;
            cakeModel.rotation.x += deltaMove.y * 0.01;
        }

        previousMousePosition = { x: e.offsetX, y: e.offsetY };
    });

    container.addEventListener('mouseup', () => {
        isDragging = false;
    });

    container.addEventListener('mouseleave', () => {
        isDragging = false;
    });

    // 滚轮缩放
    container.addEventListener('wheel', (e) => {
        e.preventDefault();
        const zoomSpeed = 0.1;
        camera.position.z += e.deltaY * 0.001 * zoomSpeed;
        camera.position.z = Math.max(2, Math.min(10, camera.position.z));
    });

    // 空格键切换自动旋转
    document.addEventListener('keydown', (e) => {
        if (e.code === 'Space') {
            e.preventDefault();
            autoRotate = !autoRotate;
        }
    });

    // 窗口大小调整
    window.addEventListener('resize', () => {
        const width = container.clientWidth;
        const height = container.clientHeight;
        camera.aspect = width / height;
        camera.updateProjectionMatrix();
        renderer.setSize(width, height);
    });

    // 动画循环
    function animate() {
        requestAnimationFrame(animate);

        // 自动旋转
        if (autoRotate && cakeModel) {
            cakeModel.rotation.y += 0.005;
        }

        renderer.render(scene, camera);
    }

    animate();

    // 返回查看器实例
    return {
        scene: scene,
        camera: camera,
        renderer: renderer,
        cakeModel: cakeModel,
        toggleAutoRotate: () => {
            autoRotate = !autoRotate;
        },
        resetView: () => {
            camera.position.set(0, 0, 5);
            camera.lookAt(0, 0, 0);
            if (cakeModel) {
                cakeModel.rotation.set(0, 0, 0);
            }
        }
    };
}
