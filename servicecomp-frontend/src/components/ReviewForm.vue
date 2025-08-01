<template>
  <div class="review-form">
    <el-dialog
      v-model="dialogVisible"
      title="提交评价"
      width="500px"
    >
      <el-form :model="reviewForm" :rules="rules" ref="formRef" label-width="80px">
        <el-form-item label="评分" prop="rating">
          <el-rate
            v-model="reviewForm.rating"
            :max="5"
            :texts="['很差', '较差', '一般', '较好', '很好']"
            show-text
          />
        </el-form-item>
        <el-form-item label="评价内容" prop="comment">
          <el-input
            v-model="reviewForm.comment"
            type="textarea"
            :rows="4"
            placeholder="请输入您的评价内容"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="handleSubmitReview" :loading="submitting">
            提交评价
          </el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, defineProps, defineEmits, watch } from 'vue'
import { ElMessage } from 'element-plus'
import { submitReview as submitReviewApi } from '../api/reviews'

const props = defineProps({
  orderEntryId: {
    type: Number,
    required: true
  },
  visible: {
    type: Boolean,
    default: false
  }
})

const emit = defineEmits(['update:visible', 'review-submitted'])

const dialogVisible = ref(props.visible)
const submitting = ref(false)
const formRef = ref(null)

const reviewForm = ref({
  order_entry_id: props.orderEntryId,
  rating: 5,
  comment: ''
})

const rules = {
  rating: [
    { required: true, message: '请选择评分', trigger: 'change' }
  ],
  comment: [
    { required: true, message: '请输入评价内容', trigger: 'blur' },
    { min: 2, max: 200, message: '评价内容长度在2到200个字符之间', trigger: 'blur' }
  ]
}

const handleSubmitReview = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      submitting.value = true
      try {
        await submitReviewApi(reviewForm.value)
        ElMessage.success('评价提交成功')
        emit('review-submitted')
        dialogVisible.value = false
      } catch (error) {
        ElMessage.error('评价提交失败，请稍后重试')
      } finally {
        submitting.value = false
      }
    }
  })
}

// 监听visible属性变化
watch(() => props.visible, (newVal) => {
  dialogVisible.value = newVal
})

// 监听对话框关闭
watch(dialogVisible, (newVal) => {
  emit('update:visible', newVal)
})
</script>

<style scoped>
.review-form {
  width: 100%;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}
</style> 