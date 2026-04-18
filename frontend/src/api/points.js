import request from './request'

export function getPointsInfo() {
  return request.get('/points/info')
}

export function exchangeCake(cakeId) {
  return request.post(`/points/exchange/${cakeId}`)
}
