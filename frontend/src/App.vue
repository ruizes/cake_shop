<template>
  <el-config-provider :locale="zhCn">
    <div id="app">
      <router-view />
    </div>
  </el-config-provider>
</template>

<script setup>
import zhCn from 'element-plus/dist/locale/zh-cn.mjs'
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: 'Microsoft YaHei', Arial, sans-serif;
  background-color: #f5f5f5;
}

#app {
  min-height: 100vh;
}

a {
  text-decoration: none;
  color: inherit;
}

.el-button--primary {
  background-color: #ff6b6b;
  border-color: #ff6b6b;
}

.el-button--primary:hover {
  background-color: #ff8787;
  border-color: #ff8787;
}

.el-pagination {
  justify-content: flex-end;
  margin-top: 20px;
}
</style>
