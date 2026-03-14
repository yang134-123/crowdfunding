import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    { path: '/', redirect: '/login' },
    {
      path: '/manager',
      component: () => import('@/views/Manager.vue'),
      children: [
        { path: 'home', meta: { name: '系统首页' }, component: () => import('@/views/manager/Home.vue'),  },
        { path: 'admin', meta: { name: '管理员信息' }, component: () => import('@/views/manager/Admin.vue'), },
        { path: 'notice', meta: { name: '系统公告' }, component: () => import('@/views/manager/Notice.vue'), },
        { path: 'person', meta: { name: '个人资料' }, component: () => import('@/views/manager/Person.vue'), },
        { path: 'password', meta: { name: '修改密码' }, component: () => import('@/views/manager/Password.vue'), },
        { path: 'user', meta: { name: '用户信息' }, component: () => import('@/views/manager/User.vue'), },
        { path: 'activity', meta: { name: '活动信息' }, component: () => import('@/views/manager/Activity.vue'), },
        { path: 'activityCost', meta: { name: '公益事项' }, component: () => import('@/views/manager/ActivityCost.vue'), },
        { path: 'carousel', meta: { name: '轮播图信息' }, component: () => import('@/views/manager/Carousel.vue'), },
        { path: 'project', meta: { name: '众筹项目' }, component: () => import('@/views/manager/Project.vue'), },
        { path: 'withDraw', meta: { name: '提现信息' }, component: () => import('@/views/manager/WithDraw.vue'), },
        { path: 'donate', meta: { name: '捐赠信息' }, component: () => import('@/views/manager/Donate.vue'), },
        { path: 'story', meta: { name: '爱心事迹' }, component: () => import('@/views/manager/Story.vue'), },
        { path: 'comment', meta: { name: '爱心事迹' }, component: () => import('@/views/manager/Comment.vue'), },
        { path: 'message', meta: { name: '留言信息' }, component: () => import('@/views/manager/Message.vue'), },
      ]
    },
    {
      path: '/front',
      component: () => import('@/views/Front.vue'),
      children: [
        { path: 'home', component: () => import('@/views/front/Home.vue'),  },
        { path: 'person', component: () => import('@/views/front/Person.vue'),  },
        { path: 'password', component: () => import('@/views/front/Password.vue'),  },
        { path: 'detail', component: () => import('@/views/front/Detail.vue'),  },
        { path: 'activity', component: () => import('@/views/front/Activity.vue'),  },
        { path: 'userProject', component: () => import('@/views/front/UserProject.vue'),  },
        { path: 'project', component: () => import('@/views/front/Project.vue'),  },
        { path: 'userWithDraw', component: () => import('@/views/front/UserWithDraw.vue'),  },
        { path: 'userDonate', component: () => import('@/views/front/UserDonate.vue'),  },
        { path: 'userStory', component: () => import('@/views/front/UserStory.vue'),  },
        { path: 'story', component: () => import('@/views/front/Story.vue'),  },
        { path: 'storyDetail', component: () => import('@/views/front/StoryDetail.vue'),  },
        { path: 'userComment', component: () => import('@/views/front/UserComment.vue'),  },
        { path: 'message', component: () => import('@/views/front/Message.vue'),  },
        { path: 'notice', component: () => import('@/views/front/Notice.vue'),  },
      ]
    },
    { path: '/login', component: () => import('@/views/Login.vue') },
    { path: '/register', component: () => import('@/views/Register.vue') },
    { path: '/404', component: () => import('@/views/404.vue') },
    { path: '/:pathMatch(.*)', redirect: '/404' }
  ]
})

router.beforeEach(() => {
  window.scroll({ top: 0, behavior: "smooth" })
})

export default router
