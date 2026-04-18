import request from './request'

export function purchaseAll() {
  return request.post('/order/purchaseAll')
}

export function getOrderList() {
  return request.get('/order/list')
}

export function getOrderDetail() {
  return request.get('/order/detail')
}

export function getOrderInfos() {
  return request.get('/order/info')
}

export function cancelOrder(orderId) {
  return request.post(`/order/cancel/${orderId}`)
}

export function payOrder(orderId) {
  return request.post(`/order/pay/${orderId}`)
}

export function deliveryOrder(orderId) {
  return request.post(`/order/delivery/${orderId}`)
}
