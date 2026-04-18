<template>
  <footer class="footer">
    <div class="footer-container">
      <div class="footer-section">
        <h3>关于我们</h3>
        <p>OneCake 是一家专业的在线蛋糕店，为您提供新鲜美味的各类蛋糕和甜点。</p>
      </div>
      <div class="footer-section">
        <h3>快速链接</h3>
        <ul>
          <li><router-link to="/home">首页</router-link></li>
          <li><router-link to="/shop">商品列表</router-link></li>
          <li><router-link to="/cart">购物车</router-link></li>
        </ul>
      </div>
      <div class="footer-section">
        <h3>联系方式</h3>
        <p><el-icon><Phone /></el-icon> 400-888-8888</p>
        <p><el-icon><Message /></el-icon> service@onecake.com</p>
        <p><el-icon><Location /></el-icon> 北京市朝阳区xxx街道xxx号</p>
      </div>
    </div>
    <div class="footer-bottom">
      <p>&copy; 2024 OneCake. All rights reserved.</p>
    </div>
  </footer>
</template>

<script setup>
</script>

<style scoped>
.footer {
  background: #333;
  color: #ccc;
  margin-top: 50px;
}

.footer-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 40px 20px;
  display: flex;
  justify-content: space-between;
  flex-wrap: wrap;
}

.footer-section {
  flex: 1;
  min-width: 200px;
  margin-bottom: 20px;
}

.footer-section h3 {
  color: #fff;
  margin-bottom: 20px;
  font-size: 16px;
}

.footer-section p {
  line-height: 1.8;
  display: flex;
  align-items: center;
  gap: 8px;
}

.footer-section ul {
  list-style: none;
  padding: 0;
}

.footer-section li {
  margin-bottom: 10px;
}

.footer-section a {
  color: #ccc;
  text-decoration: none;
  transition: color 0.3s;
}

.footer-section a:hover {
  color: #ff6b6b;
}

.footer-bottom {
  border-top: 1px solid #444;
  padding: 20px;
  text-align: center;
  color: #888;
}
</style>
