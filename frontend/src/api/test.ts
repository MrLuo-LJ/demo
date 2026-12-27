export const UserApi = (params?: object) => {
  return request.post<UserData>('jj', params)
}