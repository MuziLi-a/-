import { defineStore } from 'pinia'

export const useAppStore = defineStore('app', {
  state: () => ({
    name: 'fullstack-app',
    requestCount: 0
  }),
  actions: {
    recordRequest() {
      this.requestCount += 1
    }
  }
})
