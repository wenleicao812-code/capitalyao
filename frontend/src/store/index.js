import Vue from 'vue'
import Vuex from 'vuex'

Vue.use(Vuex)

export default new Vuex.Store({
  state: {
    token: localStorage.getItem('token') || '',
    userInfo: JSON.parse(localStorage.getItem('userInfo') || '{}'),
    userRole: localStorage.getItem('userRole') || ''
  },
  mutations: {
    SET_TOKEN(state, token) {
      state.token = token
      localStorage.setItem('token', token)
    },
    SET_USER_INFO(state, userInfo) {
      state.userInfo = userInfo
      localStorage.setItem('userInfo', JSON.stringify(userInfo))
    },
    SET_USER_ROLE(state, role) {
      state.userRole = role
      localStorage.setItem('userRole', role)
    },
    CLEAR_USER(state) {
      state.token = ''
      state.userInfo = {}
      state.userRole = ''
      localStorage.removeItem('token')
      localStorage.removeItem('userInfo')
      localStorage.removeItem('userRole')
    }
  },
  actions: {
    login({ commit }, { token, user, role }) {
      commit('SET_TOKEN', token)
      commit('SET_USER_INFO', user)
      commit('SET_USER_ROLE', role)
    },
    logout({ commit }) {
      commit('CLEAR_USER')
    }
  }
})
