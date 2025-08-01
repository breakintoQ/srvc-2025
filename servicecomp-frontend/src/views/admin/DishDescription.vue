<template>
  <div class="dish-desc-admin">
    <h2>菜品描述管理</h2>
    <el-table :data="dishes" style="width: 100%" @row-click="handleRowClick">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="title" label="菜品名称" />
      <el-table-column prop="description" label="描述" show-overflow-tooltip />
      <el-table-column prop="flavor" label="口味" />
      <el-table-column prop="is_vegetarian" label="素食">
        <template #default="scope">
          <el-tag :type="scope.row.is_vegetarian ? 'success' : 'info'">
            {{ scope.row.is_vegetarian ? '是' : '否' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="120">
        <template #default="scope">
          <el-button type="primary" size="small" @click.stop="editDish(scope.row)">编辑</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 编辑对话框 -->
    <el-dialog v-model="dialogVisible" title="编辑菜品描述" width="500px">
      <el-form :model="editForm" label-width="80px">
        <el-form-item label="菜品名称">
          <el-input v-model="editForm.title" disabled />
        </el-form-item>
        <el-form-item label="描述">
          <el-input
            v-model="editForm.description"
            type="textarea"
            :rows="4"
            placeholder="请输入菜品描述"
          />
        </el-form-item>
        <el-form-item label="口味">
          <el-input v-model="editForm.flavor" placeholder="如：微辣、咸鲜、清淡等" />
        </el-form-item>
        <el-form-item label="素食">
          <el-switch
            v-model="editForm.is_vegetarian"
            active-text="是"
            inactive-text="否"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSave">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getAllDishesInfo, getDishInfoById, updateDishInfo } from '../../api/admin'

const dishes = ref([])
const dialogVisible = ref(false)
const editForm = ref({
  id: null,
  title: '',
  description: '',
  flavor: '',
  is_vegetarian: false
})

// 获取所有菜品描述
const fetchDishes = async () => {
  try {
    dishes.value = await getAllDishesInfo()
  } catch (e) {
    ElMessage.error('获取菜品列表失败')
  }
}

// 编辑按钮
const editDish = async (row) => {
  try {
    const detail = await getDishInfoById(row.id)
    console.log(detail)
    editForm.value = {
      id: detail.id,
      title: detail.title,
      description: detail.description || '',
      flavor: detail.flavor || '',
      is_vegetarian: !!detail.is_vegetarian
    }
    dialogVisible.value = true
  } catch (e) {
    ElMessage.error('获取菜品详情失败')
  }
}

// 保存
const handleSave = async () => {
  try {
    console.log(editForm.value)
    await updateDishInfo({
      id: editForm.value.id,
      description: editForm.value.description,
      flavor: editForm.value.flavor,
      is_vegetarian: editForm.value.is_vegetarian
    })
    ElMessage.success('保存成功')
    dialogVisible.value = false
    fetchDishes()
  } catch (e) {
    ElMessage.error('保存失败')
  }
}

onMounted(fetchDishes)
</script>

<style scoped>
.dish-desc-admin {
  padding: 24px;
}
</style> 