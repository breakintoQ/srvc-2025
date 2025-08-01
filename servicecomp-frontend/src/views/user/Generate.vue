<template>
    <div class="header">
        <h1>智能chat管理</h1>
    </div>
    <div class="ai-report-generator">
        <iframe
 src="http://717.cherr.cc:30080/chatbot/f0SVedLQypSGPWhf"
 style="width: 100%; height: 80%; min-height: 550px"
 frameborder="0"
 allow="microphone">
</iframe>
    </div>
</template>

<script setup>
import { ref, onMounted, nextTick } from 'vue'
import { ElProgress } from 'element-plus'
import axios from 'axios'

const prompt = ref('')
const reportHtml = ref('')
const loading = ref(false)
const error = ref('')
const reportContainer = ref(null)

// 创建专用于AI报表的axios实例
const aiAPI = axios.create({
  baseURL: 'http://localhost:5111',
  headers: {
    'Content-Type': 'application/json'
  }
})

// 安全处理HTML字符串的辅助函数
function safeHtmlContent(htmlString) {
    // 不做转义处理，直接返回原始字符串
    // 因为浏览器会正确解析脚本标签和模板字符串
    // 唯一需要的转义已经在模板字符串中完成
    return htmlString;
}

async function generateReport() {
    if (!prompt.value.trim()) {
        error.value = '请输入报表需求后再生成。'
        return
    }
    loading.value = true
    error.value = ''
    reportHtml.value = ''
    try {
        // 使用aiAPI实例直接请求
        const response = await aiAPI.post('/ai/report', { prompt: prompt.value })
        if (!response.data) {
            throw new Error('AI 服务返回错误')
        }
        const data = response.data
        
        // 处理HTML内容 - 支持多种返回格式
        const htmlContent = data.html || data.content || data.response || ''
        reportHtml.value = safeHtmlContent(htmlContent)
        
        // 等待 DOM 更新后执行脚本
        await nextTick()
        renderReport()
    } catch (e) {
        error.value = e.message
    } finally {
        loading.value = false
    }
}

function renderReport() {
    if (!reportContainer.value) return;
    
    // 直接设置 innerHTML
    reportContainer.value.innerHTML = reportHtml.value;
    
    // 处理 script 标签并执行
    const scripts = Array.from(reportContainer.value.querySelectorAll('script'));
    scripts.forEach(oldScript => {
        const newScript = document.createElement('script');
        
        // 复制属性
        Array.from(oldScript.attributes).forEach(attr => 
            newScript.setAttribute(attr.name, attr.value)
        );
        
        // 复制内容
        newScript.textContent = oldScript.textContent;
        
        // 替换旧脚本
        oldScript.parentNode.replaceChild(newScript, oldScript);
    });
}
</script>

<style scoped>
.ai-report-generator {
    padding: 16px;
    max-width: 1200px;
    margin: 0 auto;
}

.prompt-area {
    display: flex;
    flex-direction: column;
    margin-bottom: 16px;
    background-color: #f9f9f9;
    padding: 16px;
    border-radius: 8px;
}

textarea {
    width: 100%;
    resize: vertical;
    padding: 12px;
    font-size: 14px;
    margin-bottom: 12px;
    border: 1px solid #dcdfe6;
    border-radius: 4px;
    min-height: 100px;
}

.buttons {
    display: flex;
    justify-content: flex-start;
    align-items: center;
}

button {
    padding: 10px 20px;
    cursor: pointer;
    border-radius: 4px;
    font-weight: 500;
    border: none;
    transition: background-color 0.3s, opacity 0.3s;
}

button:hover {
    opacity: 0.9;
}

button:disabled {
    cursor: not-allowed;
    opacity: 0.6;
}

.primary-btn {
    background-color: #409EFF;
    color: white;
}

.error {
    color: #F56C6C;
    background-color: #FEF0F0;
    padding: 12px;
    border-radius: 4px;
    margin-bottom: 16px;
}

.loading {
    display: flex;
    flex-direction: column;
    align-items: center;
    margin: 40px 0;
}

.report-container {
    margin-top: 24px;
    padding: 20px;
    background-color: white;
    border-radius: 8px;
    box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
    overflow: auto;
}
</style>

