import request from './request'

export function register(username, phone, pass) {
  return request.post('/user/register', null, {
    params: { username, phone, pass }
  })
}

export function getUserInfo() {
  return request.get('/user/info')
}

export function updateUserInfo(data) {
  return request.post('/user/info/update', data)
}

export function changePassword(oldPass, newPass) {
  return request.post('/user/password/change', null, {
    params: { oldPass, newPass }
  })
}
