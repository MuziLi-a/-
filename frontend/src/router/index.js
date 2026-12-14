import { createRouter, createWebHistory } from 'vue-router'
import UserView from '../views/UserView.vue'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', name: 'users', component: UserView },
    { path: '/:pathMatch(.*)*', redirect: '/' }
  ]
})

export default router
