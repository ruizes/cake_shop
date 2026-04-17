import request from './request'

export function getAllOrders() {
  return request.get('/manage/orders')
}

export function getAllUsers() {
  return request.get('/manage/users')
}

export function getUserById(userId) {
  return request.get(`/manage/user/${userId}`)
}

export function updateUser(data) {
  return request.post('/manage/user/update', data)
}

export function getAllProducts() {
  return request.get('/manage/products')
}

export function getProductById(productId) {
  return request.get(`/manage/product/${productId}`)
}

export function saveProduct(data) {
  return request.post('/manage/product/save', data)
}

export function toggleProductStatus(cakeId) {
  return request.post(`/manage/product/status/${cakeId}`)
}

export function getWeekSaleStatistics() {
  return request.get('/manage/statistics/weekSale')
}
