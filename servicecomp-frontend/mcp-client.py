from openai import OpenAI
from flask import Flask, request, jsonify
from flask_cors import CORS


app = Flask(__name__)
CORS(app, resources={r"/*": {"origins": "*"}})
GRAPH = """<div>
    <h3>用户评级占比分析</h3>
    <div id="reviewPieChart" style="width: 100%; height: 400px;"></div>
    <div class="summary">
        <h4>总结</h4>
        <p>根据用户评级占比分析，5星评级占比最高，达到50.00%，显示用户满意度较高；2星评级占比为25.00%，需要重点关注；4星评级占比12.50%；1星和3星评级占比均为0.00%。整体来看，75%的用户给出4星及以上评价，但仍有25%的用户给出较低评分，建议针对2星评价用户进行深度调研和改进。</p>
    </div>
    <script>
        // 使用原生JS创建评级饼图
        function createReviewPieChart() {
            const reviews = [
                { rating: 5 },
                { rating: 5 },
                { rating: 5 },
                { rating: 5 },
                { rating: 2 },
                { rating: 5 },
                { rating: 2 },
                { rating: 4 }
            ];

            // 初始化 1-5 星级的计数
            const counts = { 1: 0, 2: 0, 3: 0, 4: 0, 5: 0 };
            reviews.forEach(r => {
                if (counts.hasOwnProperty(r.rating)) {
                    counts[r.rating]++;
                }
            });

            // 构造数据数组，只包含有数据的评级
            const colors = ["#F56C6C", "#E6A23C", "#909399", "#67C23A", "#409EFF"];
            const data = Object.keys(counts)
                .map((r, index) => ({
                    rating: r + "星",
                    count: counts[r],
                    color: colors[index],
                    ratingNum: parseInt(r)
                }))
                .filter(item => item.count > 0) // 只显示有数据的评级
                .sort((a, b) => a.ratingNum - b.ratingNum);

            const container = document.getElementById("reviewPieChart");
            container.innerHTML = "";

            // 计算总评价数和每个评级的百分比
            const totalReviews = data.reduce((sum, item) => sum + item.count, 0);
            data.forEach(item => {
                item.percentage = ((item.count / totalReviews) * 100).toFixed(2) + "%";
            });

            // 创建饼图容器
            const pieContainer = document.createElement("div");
            pieContainer.style.position = "relative";
            pieContainer.style.width = "300px";
            pieContainer.style.height = "300px";
            pieContainer.style.margin = "20px auto";

            // 创建图例容器
            const legendContainer = document.createElement("div");
            legendContainer.style.display = "flex";
            legendContainer.style.flexWrap = "wrap";
            legendContainer.style.justifyContent = "center";
            legendContainer.style.marginTop = "20px";

            // 创建饼图
            const canvas = document.createElement("canvas");
            canvas.width = 300;
            canvas.height = 300;
            pieContainer.appendChild(canvas);

            const ctx = canvas.getContext("2d");
            const centerX = canvas.width / 2;
            const centerY = canvas.height / 2;
            const radius = Math.min(centerX, centerY) - 10;

            let startAngle = 0;

            data.forEach((item, index) => {
                const sliceAngle = (item.count / totalReviews) * 2 * Math.PI;
                const midAngle = startAngle + sliceAngle / 2;

                // 绘制扇形
                ctx.beginPath();
                ctx.fillStyle = item.color;
                ctx.moveTo(centerX, centerY);
                ctx.arc(centerX, centerY, radius, startAngle, startAngle + sliceAngle);
                ctx.closePath();
                ctx.fill();

                // 添加标签
                const labelX = centerX + Math.cos(midAngle) * (radius * 0.7);
                const labelY = centerY + Math.sin(midAngle) * (radius * 0.7);

                ctx.fillStyle = "#333";
                ctx.font = "12px Arial";
                ctx.textAlign = "center";
                ctx.textBaseline = "middle";
                ctx.fillText(item.percentage, labelX, labelY);

                startAngle += sliceAngle;

                // 创建图例
                const legendItem = document.createElement("div");
                legendItem.style.display = "flex";
                legendItem.style.alignItems = "center";
                legendItem.style.margin = "5px 10px";

                const colorBox = document.createElement("div");
                colorBox.style.width = "15px";
                colorBox.style.height = "15px";
                colorBox.style.backgroundColor = item.color;
                colorBox.style.marginRight = "5px";

                const legendText = document.createElement("span");
                legendText.textContent = `${item.rating}: ${item.count}条 (${item.percentage})`;

                legendItem.appendChild(colorBox);
                legendItem.appendChild(legendText);
                legendContainer.appendChild(legendItem);
            });

            container.appendChild(pieContainer);
            container.appendChild(legendContainer);
        }

        // 在容器挂载后执行
        setTimeout(createReviewPieChart, 100);
    </script>
</div>"""
# @app.route("/ai/report", methods=["POST"])
# def ai_chat():
#     print("Received request:", request.json)
#     data = request.get_json()
#     query = data.get("prompt") if data else None
#     try:
#         client = OpenAI(
#             api_key="sk-460b6689b7164d0b982f9ae98e51cc10",
#             base_url="https://api.deepseek.com",
#         )
#         # Call OpenAI API
#         response = client.chat.completions.create(
#             model="deepseek-chat",
#             messages=[
#                 {
#                     "role": "system",
#                     "content": "你是鸿蒙开发小助手，如果提到你的身份，请记住你由学生杨昊岩开发。生成的内容要尽量简洁明了，避免冗长的解释。",
#                 },
#                 {"role": "user", "content": query},
#             ],
#         )
#         ai_response = response.choices[0].message.content
#         print("AI response:", ai_response)
#         return ai_response
#     except Exception as e:
#         return 0


@app.route("/ai/report", methods=["POST"])
def ai_chat():
    print("Received request:", request.json)
    data = request.get_json()
    query = data.get("prompt") if data else None
    if not query:
        return jsonify({"error": "No prompt provided"}), 400
    try:
        # client = OpenAI(
        #     api_key="sk-EpqYedtxK8r45MzNFEd5AHBVMM9YPCD8ZnyYwhskNK7GHGPaHmFm",
        #     base_url="https://api.oaipro.com",
        # )
        client = OpenAI(
            api_key="sk-460b6689b7164d0b982f9ae98e51cc10",
            base_url="https://api.deepseek.com",
        )
        # Call OpenAI API
        response = client.chat.completions.create(
            model="deepseek-chat",
            messages=[
                {
                    "role": "system",
                    "content": "你擅长使用原生 html 和 javascript 来根据餐厅营业数据编写可渲染的可视化图表",
                },
                {
                    "role": "user",
                    "content": "我需要一个柱状图来表示当前餐厅评价情况，按照评价等级区分",
                },
                {
                    "role": "assistant",
                    "content": """<div>
    <h3>用户评级分析</h3>
    <div id="reviewChart" style="width: 100%; height: 400px;"></div>
    <div class="summary">
        <h4>总结</h4>
        <p>根据用户评级数据分析，5星评级最多，共有4条评价，占总评价的50%；2星评级有2条，占25%；4星评级有1条，占12.5%；1星和3星评级均为0条。整体用户满意度较高，但仍有25%的用户给出较低评分，需要关注改进。</p>
    </div>
    <script>
        function createReviewChart() {
            const reviews = [
                { rating: 5 },
                { rating: 5 },
                { rating: 5 },
                { rating: 5 },
                { rating: 2 },
                { rating: 5 },
                { rating: 2 },
                { rating: 4 }
            ];

            // 初始化 1-5 星级的计数，缺失则为 0
            const counts = { 1: 0, 2: 0, 3: 0, 4: 0, 5: 0 };
            reviews.forEach(r => {
                if (counts.hasOwnProperty(r.rating)) {
                    counts[r.rating]++;
                }
            });

            // 构造数据数组
            const data = Object.keys(counts)
                .map(r => ({ rating: r + "星", count: counts[r] }))
                .sort((a, b) => parseInt(a.rating) - parseInt(b.rating));

            const container = document.getElementById("reviewChart");
            container.innerHTML = "";

            // 创建简单柱状图
            const maxCount = Math.max(...data.map(d => d.count));
            const chartHeight = 300;

            const chartDiv = document.createElement("div");
            chartDiv.style.display = "flex";
            chartDiv.style.height = chartHeight + "px";
            chartDiv.style.alignItems = "flex-end";
            chartDiv.style.justifyContent = "space-around";
            chartDiv.style.marginTop = "20px";

            data.forEach(item => {
                const bar = document.createElement("div");
                const height = maxCount > 0 ? (item.count / maxCount) * chartHeight : 0;

                bar.style.width = "40px";
                bar.style.height = height + "px";
                bar.style.backgroundColor = "#409EFF";
                bar.style.marginRight = "10px";
                bar.style.position = "relative";

                // 星级标签
                const label = document.createElement("div");
                label.textContent = item.rating;
                label.style.position = "absolute";
                label.style.bottom = "-25px";
                label.style.width = "100%";
                label.style.textAlign = "center";

                // 数量标签
                const value = document.createElement("div");
                value.textContent = item.count;
                value.style.position = "absolute";
                value.style.top = "-25px";
                value.style.width = "100%";
                value.style.textAlign = "center";

                bar.appendChild(label);
                bar.appendChild(value);
                chartDiv.appendChild(bar);
            });

            container.appendChild(chartDiv);
        }

        // 延迟渲染以确保容器已挂载
        setTimeout(createReviewChart, 100);
    </script>
</div>""",
                },
                {
                    "role": "user",
                    "content": "我需要一个饼状图来表示当前餐厅评价情况占比，按照评价等级区分",
                },
                {
                    "role": "assistant",
                    "content": """<div>
    <h3>用户评级占比分析</h3>
    <div id="reviewPieChart" style="width: 100%; height: 400px;"></div>
    <div class="summary">
        <h4>总结</h4>
        <p>根据用户评级占比分析，5星评级占比最高，达到50.00%，显示用户满意度较高；2星评级占比为25.00%，需要重点关注；4星评级占比12.50%；1星和3星评级占比均为0.00%。整体来看，75%的用户给出4星及以上评价，但仍有25%的用户给出较低评分，建议针对2星评价用户进行深度调研和改进。</p>
    </div>
    <script>
        // 使用原生JS创建评级饼图
        function createReviewPieChart() {
            const reviews = [
                { rating: 5 },
                { rating: 5 },
                { rating: 5 },
                { rating: 5 },
                { rating: 2 },
                { rating: 5 },
                { rating: 2 },
                { rating: 4 }
            ];

            // 初始化 1-5 星级的计数
            const counts = { 1: 0, 2: 0, 3: 0, 4: 0, 5: 0 };
            reviews.forEach(r => {
                if (counts.hasOwnProperty(r.rating)) {
                    counts[r.rating]++;
                }
            });

            // 构造数据数组，只包含有数据的评级
            const colors = ["#F56C6C", "#E6A23C", "#909399", "#67C23A", "#409EFF"];
            const data = Object.keys(counts)
                .map((r, index) => ({
                    rating: r + "星",
                    count: counts[r],
                    color: colors[index],
                    ratingNum: parseInt(r)
                }))
                .filter(item => item.count > 0) // 只显示有数据的评级
                .sort((a, b) => a.ratingNum - b.ratingNum);

            const container = document.getElementById("reviewPieChart");
            container.innerHTML = "";

            // 计算总评价数和每个评级的百分比
            const totalReviews = data.reduce((sum, item) => sum + item.count, 0);
            data.forEach(item => {
                item.percentage = ((item.count / totalReviews) * 100).toFixed(2) + "%";
            });

            // 创建饼图容器
            const pieContainer = document.createElement("div");
            pieContainer.style.position = "relative";
            pieContainer.style.width = "300px";
            pieContainer.style.height = "300px";
            pieContainer.style.margin = "20px auto";

            // 创建图例容器
            const legendContainer = document.createElement("div");
            legendContainer.style.display = "flex";
            legendContainer.style.flexWrap = "wrap";
            legendContainer.style.justifyContent = "center";
            legendContainer.style.marginTop = "20px";

            // 创建饼图
            const canvas = document.createElement("canvas");
            canvas.width = 300;
            canvas.height = 300;
            pieContainer.appendChild(canvas);

            const ctx = canvas.getContext("2d");
            const centerX = canvas.width / 2;
            const centerY = canvas.height / 2;
            const radius = Math.min(centerX, centerY) - 10;

            let startAngle = 0;

            data.forEach((item, index) => {
                const sliceAngle = (item.count / totalReviews) * 2 * Math.PI;
                const midAngle = startAngle + sliceAngle / 2;

                // 绘制扇形
                ctx.beginPath();
                ctx.fillStyle = item.color;
                ctx.moveTo(centerX, centerY);
                ctx.arc(centerX, centerY, radius, startAngle, startAngle + sliceAngle);
                ctx.closePath();
                ctx.fill();

                // 添加标签
                const labelX = centerX + Math.cos(midAngle) * (radius * 0.7);
                const labelY = centerY + Math.sin(midAngle) * (radius * 0.7);

                ctx.fillStyle = "#333";
                ctx.font = "12px Arial";
                ctx.textAlign = "center";
                ctx.textBaseline = "middle";
                ctx.fillText(item.percentage, labelX, labelY);

                startAngle += sliceAngle;

                // 创建图例
                const legendItem = document.createElement("div");
                legendItem.style.display = "flex";
                legendItem.style.alignItems = "center";
                legendItem.style.margin = "5px 10px";

                const colorBox = document.createElement("div");
                colorBox.style.width = "15px";
                colorBox.style.height = "15px";
                colorBox.style.backgroundColor = item.color;
                colorBox.style.marginRight = "5px";

                const legendText = document.createElement("span");
                legendText.textContent = `${item.rating}: ${item.count}条 (${item.percentage})`;

                legendItem.appendChild(colorBox);
                legendItem.appendChild(legendText);
                legendContainer.appendChild(legendItem);
            });

            container.appendChild(pieContainer);
            container.appendChild(legendContainer);
        }

        // 在容器挂载后执行
        setTimeout(createReviewPieChart, 100);
    </script>
</div>""",
                },
                {
                    "role": "user",
                    "content": query,
                },
            ],
        )
        print("here")
        # ai_response = response.choices[0].message.content
        # print("AI response:", ai_response)
        return jsonify({"html": GRAPH}), 200
    except Exception as e:
        print("Error:", str(e))
        # return jsonify({"error": str(e)}), 500

if __name__ == "__main__":
    app.run(debug=True, host="0.0.0.0", port=5111)
