<template>
  <div class="dish-reviews">
    <div class="reviews-header">
      <div class="rating-summary">
        <div class="average-rating">
          <span class="rating-number">{{ averageRanking }}</span>
          <el-rate
            v-model="averageRanking"
            disabled
            show-score
            text-color="#ff9900"
          />
        </div>
        <span class="rating-count">共 {{ reviews.length }} 条评价</span>
      </div>
    </div>

    <div class="reviews-list">
      <div v-for="review in reviews" :key="review.id" class="review-item">
        <div class="review-header">
          <div class="review-rating">
            <el-rate
              v-model="review.rating"
              disabled
              show-score
              text-color="#ff9900"
            />
          </div>
          <div class="review-time">
            {{ formatDate(review.created_at) }}
          </div>
        </div>
        <div class="review-content">
          {{ review.comment }}
        </div>
      </div>
    </div>

    <div v-if="reviews.length === 0" class="no-reviews">
      暂无评价
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'

const props = defineProps({
  dishId: {
    type: Number,
    required: true
  }
})

const reviews = ref([])
const averageRanking = ref(0)
const loading = ref(false)

const fetchReviews = async () => {
  loading.value = true
  try {
    const response = await fetch('/api/dishes/' + props.dishId + '/reviews')
    if (!response.ok) {
      throw new Error('获取评价失败')
    }
    const data = await response.json()
    reviews.value = data.reviews
    averageRanking.value = data.average_ranking
  } catch (error) {
    ElMessage.error('获取评价失败，请稍后重试')
  } finally {
    loading.value = false
  }
}

const formatDate = (dateString) => {
  const date = new Date(dateString)
  return date.toLocaleString('zh-CN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit',
    hour: '2-digit',
    minute: '2-digit'
  })
}

onMounted(() => {
  fetchReviews()
})
</script>

<style scoped>
.dish-reviews {
  padding: 20px;
}

.reviews-header {
  margin-bottom: 24px;
}

.rating-summary {
  display: flex;
  align-items: center;
  gap: 16px;
}

.average-rating {
  display: flex;
  align-items: center;
  gap: 8px;
}

.rating-number {
  font-size: 24px;
  font-weight: bold;
  color: #ff9900;
}

.rating-count {
  color: #666;
}

.reviews-list {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.review-item {
  padding: 16px;
  border-bottom: 1px solid #eee;
}

.review-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}

.review-time {
  color: #999;
  font-size: 14px;
}

.review-content {
  color: #333;
  line-height: 1.6;
}

.no-reviews {
  text-align: center;
  color: #999;
  padding: 40px 0;
}
</style> 