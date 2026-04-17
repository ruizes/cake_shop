import request from './request'

export function addToCart(cakeId, quantity) {
  return request.post('/cart/add', null, {
    params: { cakeId, quantity }
  })
}

export function getCartCount() {
  return request.get('/cart/count')
}

export function getCartDetail() {
  return request.get('/cart/detail')
}

export function changeQuantity(cakeId, operation) {
  return request.post('/cart/changeQuantity', null, {
    params: { cakeId, operation }
  })
}

export function removeFromCart(cakeId) {
  return request.delete(`/cart/remove/${cakeId}`)
}
