<template>
  <div>
    <div class="front-header">
      <div class="front-header-left">
        <img src="@/assets/imgs/logo.png" alt="">
        <div class="title">爱心众筹平台</div>
      </div>
      <div class="front-header-center">
        <el-menu :default-active="router.currentRoute.value.path" router mode="horizontal">
          <el-menu-item index="/front/home">首页</el-menu-item>
          <el-menu-item index="/front/project">爱心众筹</el-menu-item>
          <el-menu-item index="/front/activity">公益活动</el-menu-item>
          <el-menu-item index="/front/story">爱心事迹</el-menu-item>
          <el-menu-item index="/front/message">留言板</el-menu-item>
          <el-menu-item index="/front/notice">系统公告</el-menu-item>
        </el-menu>
      </div>
      <div class="front-header-right">
        <div v-if="!data.user.id">
          <el-button @click="router.push('/login')">登录</el-button>
          <el-button @click="router.push('/register')">注册</el-button>
        </div>
        <div v-else>
          <el-dropdown style="cursor: pointer; height: 60px">
            <div style="display: flex; align-items: center; color: white">
              <img style="width: 40px; height: 40px; border-radius: 50%;" :src="data.user.avatar" alt="">
              <span style="margin-left: 5px;">{{ data.user.name }}</span><el-icon><arrow-down /></el-icon>
            </div>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item @click="router.push('/front/userProject')">我的众筹</el-dropdown-item>
                <el-dropdown-item @click="router.push('/front/userWithDraw')">我的提现</el-dropdown-item>
                <el-dropdown-item @click="router.push('/front/userDonate')">我的捐赠</el-dropdown-item>
                <el-dropdown-item @click="router.push('/front/userStory')">爱心事迹</el-dropdown-item>
                <el-dropdown-item @click="router.push('/front/userComment')">我的评论</el-dropdown-item>
                <el-dropdown-item @click="router.push('/front/person')">个人信息</el-dropdown-item>
                <el-dropdown-item @click="router.push('/front/password')">修改密码</el-dropdown-item>
                <el-dropdown-item @click="logout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </div>
    </div>
    <div class="main-body">
      <RouterView @updateUser="updateUser" />
    </div>

    <!-- 页脚 -->
    <Footer />
  </div>
</template>

<script setup>
  import router from "@/router/index.js";
  import { reactive } from "vue";
  import request from "@/utils/request.js";
  import Footer from '@/components/Footer.vue'

  const data = reactive({
    user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
  })

  const logout = () => {
    localStorage.removeItem('xm-user')
    router.push('/login')
  }

  const updateUser = () => {
    data.user =  JSON.parse(localStorage.getItem('xm-user') || '{}')
  }
</script>

<style scoped>
@import "@/assets/css/front.css";
</style>