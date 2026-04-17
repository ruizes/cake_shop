import request from './request'

export function getHomeBanners() {
  return request.get('/cake/home')
}

export function getAllCakes() {
  return request.get('/cake/list')
}

export function getCakeById(id) {
  return request.get(`/cake/${id}`)
}

export function searchByCategory(queryCategory) {
  return request.post('/cake/searchByCategory', null, {
    params: { queryCategory }
  })
}

export function searchProduct(name) {
  return request.post('/cake/search', null, {
    params: { name }
  })
}

export function getCategories() {
  return request.get('/cake/categories')
}
