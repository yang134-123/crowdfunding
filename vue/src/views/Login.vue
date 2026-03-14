<template>
  <div class="login-container">
    <div class="login-left"></div>

    <div class="login-right">
      <div class="login-box">
        <div class="login-title">武汉爱心众筹平台</div>

        <el-form ref="formRef" :model="data.form" :rules="data.rules">
          <el-form-item prop="username">
            <el-input
                :prefix-icon="User"
                size="large"
                v-model="data.form.username"
                placeholder="请输入账号"
            />
          </el-form-item>

          <el-form-item prop="password">
            <el-input
                show-password
                :prefix-icon="Lock"
                size="large"
                v-model="data.form.password"
                placeholder="请输入密码"
            />
          </el-form-item>

          <el-form-item prop="role">
            <el-select size="large" v-model="data.form.role" class="full-width">
              <el-option value="USER" label="普通用户" />
              <el-option value="ADMIN" label="管理员" />
            </el-select>
          </el-form-item>

          <el-form-item>
            <el-button
                class="login-btn"
                size="large"
                @click="login"
            >
              登 录
            </el-button>
          </el-form-item>

          <div class="login-footer">
            还没有账号？请 <a href="/register" class="reg-link">注册</a>
          </div>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref } from "vue";
import { User, Lock } from "@element-plus/icons-vue";
import request from "@/utils/request.js";
import { ElMessage } from "element-plus";
import router from "@/router/index.js";

const data = reactive({
  form: { role: 'ADMIN' },
  rules: {
    username: [{ required: true, message: '请输入账号', trigger: 'blur' }],
    password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
  }
})

const formRef = ref()

const login = () => {
  formRef.value.validate(valid => {
    if (valid) {
      request.post('/login', data.form).then(res => {
        if (res.code === '200') {
          ElMessage.success('登录成功')
          localStorage.setItem('xm-user', JSON.stringify(res.data))
          if (res.data.role === 'ADMIN') {
            router.push('/manager/home')
          } else {
            router.push('/front/home')
          }
        } else {
          ElMessage.error(res.msg)
        }
      })
    }
  })
}
</script>

<style scoped>
/* 全局容器 */
.login-container {
  display: flex;
  height: 100vh;
  width: 100vw;
  overflow: hidden;
  font-family: "Helvetica Neue", Helvetica, "PingFang SC", "Hiragino Sans GB", "Microsoft YaHei", Arial, sans-serif;
}

/* 左侧图片区：完美比例 2:1 */
.login-left {
  flex: 2;
  background-image: url("@/assets/imgs/huanghelou.png"); /* 请确保图片路径正确 */
  background-size: cover;
  background-position: center;
  background-repeat: no-repeat;
}

/* 右侧红色区 */
.login-right {
  flex: 1;
  background-color: #d71920; /* 更加深沉高级的红色 */
  display: flex;
  justify-content: center;
  align-items: center;
  min-width: 400px;
}

/* 登录框：核心美化部分 */
.login-box {
  width: 85%;
  max-width: 380px;
  background: #ffffff;
  padding: 50px 40px;
  border-radius: 4px;
  /* 柔和的多层阴影，营造悬浮感 */
  box-shadow: 0 10px 25px rgba(0, 0, 0, 0.2), 0 2px 4px rgba(0, 0, 0, 0.1);
  transition: all 0.3s ease;
}

.login-box:hover {
  transform: translateY(-2px);
  box-shadow: 0 15px 35px rgba(0, 0, 0, 0.25);
}

/* 标题美化 */
.login-title {
  font-weight: bold;
  font-size: 26px;
  text-align: center;
  margin-bottom: 40px;
  color: #c0392b;
  letter-spacing: 2px;
}

/* 下拉框宽度 */
.full-width {
  width: 100% !important;
}

/* 登录按钮美化 */
.login-btn {
  width: 100%;
  height: 45px;
  background-color: #c0392b !important;
  color: white !important;
  font-size: 16px;
  font-weight: bold;
  letter-spacing: 4px;
  border: none;
  border-radius: 4px;
  margin-top: 10px;
}

.login-btn:hover {
  background-color: #a93226 !important;
  opacity: 0.9;
}

/* 页脚注册样式 */
.login-footer {
  text-align: right;
  font-size: 14px;
  color: #888;
  margin-top: 15px;
}

.reg-link {
  color: #c0392b;
  text-decoration: none;
  font-weight: bold;
  margin-left: 4px;
}

.reg-link:hover {
  text-decoration: underline;
}

/* Element Plus 细节覆盖 */
:deep(.el-input__wrapper) {
  background-color: #f5f7fa; /* 输入框带一点极浅的灰，更显质感 */
  box-shadow: none !important;
  border: 1px solid #e1e4e8;
}

:deep(.el-input__wrapper.is-focus) {
  border-color: #c0392b !important;
}
</style>