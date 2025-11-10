<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>代码生成器</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    <link rel="stylesheet" href="${ctx.contextPath}/static/css/generate.css">
    <script src="${ctx.contextPath}/static/js/apiUrl.js"></script>
</head>
<body>
<div class="container">
    <header>
        <h1>代码生成器</h1>
        <p class="subtitle">快速生成代码文件，提高开发效率</p>
    </header>

    <div class="main-content">
        <div class="card">
            <h2>生成新代码</h2>
            <button id="addBtn" class="btn-primary">
                <i class="fas fa-plus-circle"></i>
                新增代码模板
            </button>

            <div class="stats">
                <div>已生成: <span id="fileCount">${folderList?size}</span> 个文件夹</div>
                <div>上次更新: <span id="lastUpdate">今天</span></div>
            </div>
        </div>

        <div class="card">
            <h2>代码生成的文件夹目录</h2>
            <ul class="file-list" id="fileList">
                <#if folderList?size gt 0>
                    <#list folderList as folder>
                        <li class="file-item">
                            <div class="file-info">
                                <i class="far fa-file-code file-icon"></i>
                                <div>
                                    <div class="file-path">
                                        <span class="project-badge ">${folder}</span>
                                    </div>
                                </div>
                            </div>
                            <button class="btn-download" onclick="downloadFile('${folder}')">
                                <i class="fas fa-download"></i>
                                下载
                            </button>
                        </li>
                    </#list>
                <#else>
                    <div class="empty-state">
                        <i class="far fa-folder-open"></i>
                        <p>暂无生成的文件</p>
                    </div>
                </#if>
            </ul>
        </div>
    </div>
</div>

<!-- 模态框 -->
<div id="modal" class="modal">
    <div class="modal-content">
        <div class="modal-header">
            <h2 class="modal-title">新增代码模板</h2>
            <button class="close-btn">&times;</button>
        </div>
        <form id="codeForm">

            <div class="form-group">
                <label for="project" class="required">项目</label>
                <select id="project">
                    <option value="0">默认</option>
                    <option value="1">活动后台</option>
                    <option value="2">活动小程序</option>
                </select>
            </div>

            <div class="form-group">
                <label for="tableName" class="required">表名</label>
                <input type="text" id="tableName" placeholder="请输入表名">
                <div class="error-message" id="tableNameError">表名是必填项</div>
            </div>

            <div class="form-group">
                <label for="folderName">文件夹名</label>
                <input type="text" id="folderName" placeholder="请输入文件夹名">
            </div>

            <div class="form-group">
                <label for="entityName">实体名</label>
                <input type="text" id="entityName" placeholder="请输入实体名">
            </div>

            <div class="loading" id="loading">
                <div class="spinner"></div>
                <p>正在生成代码，请稍候...</p>
            </div>

            <div class="success-message" id="successMessage">
                代码生成成功！
            </div>

            <div class="form-actions">
                <button type="button" class="btn-secondary" id="cancelBtn">取消</button>
                <button type="submit" class="btn-submit" id="submitBtn">生成代码</button>
            </div>
        </form>
    </div>
</div>

<script>
    // 获取DOM元素
    const addBtn = document.getElementById('addBtn');
    const modal = document.getElementById('modal');
    const closeBtn = document.querySelector('.close-btn');
    const cancelBtn = document.getElementById('cancelBtn');
    const codeForm = document.getElementById('codeForm');
    const tableNameInput = document.getElementById('tableName');
    const tableNameError = document.getElementById('tableNameError');
    const loading = document.getElementById('loading');
    const successMessage = document.getElementById('successMessage');
    const submitBtn = document.getElementById('submitBtn');
    const fileList = document.getElementById('fileList');
    const projectSelect = document.getElementById('project');
    // 下载文件函数
    function downloadFile(fileId) {
        window.location.href = DOWN_FILE_API + fileId;
    }

    // 打开模态框
    addBtn.addEventListener('click', () => {
        modal.style.display = 'flex';
        codeForm.reset();
        tableNameError.style.display = 'none';
        loading.style.display = 'none';
        successMessage.style.display = 'none';
        submitBtn.disabled = false;
    });

    // 关闭模态框
    function closeModal() {
        modal.style.display = 'none';
    }

    closeBtn.addEventListener('click', closeModal);
    cancelBtn.addEventListener('click', closeModal);

    // 点击模态框外部关闭
    modal.addEventListener('click', (e) => {
        if (e.target === modal) {
            closeModal();
        }
    });

    // 表单验证
    tableNameInput.addEventListener('input', () => {
        if (tableNameInput.value.trim() === '') {
            tableNameError.style.display = 'block';
        } else {
            tableNameError.style.display = 'none';
        }
    });

    // 表单提交
    codeForm.addEventListener('submit', async (e) => {
        e.preventDefault();

        // 验证表名
        if (tableNameInput.value.trim() === '') {
            tableNameError.style.display = 'block';
            return;
        }

        // 获取表单数据
        const formData = {
            projectCode: parseInt(projectSelect.value),
            tableName: tableNameInput.value.trim(),
            folderName: document.getElementById('folderName').value.trim(),
            entityName: document.getElementById('entityName').value.trim()
        };

        // 显示加载状态
        loading.style.display = 'block';
        submitBtn.disabled = true;

        try {
            // 调用接口
            const response = await fetch(GENERATE_API, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(formData)
            });

            // 模拟API调用延迟
            await new Promise(resolve => setTimeout(resolve, 1500));
            if(!response.ok){
                throw new Error('API调用失败');
            }
            const res = await response.json();
            if(res.success){
                // 显示成功消息
                loading.style.display = 'none';
                successMessage.style.display = 'block';
                // 2秒后关闭模态框
                setTimeout(() => {
                    closeModal();
                    location.reload(true);
                }, 2000);
            }else {
                throw new Error(res.message);
            }
        } catch (error) {
            console.error('Error:', error);
            loading.style.display = 'none';
            alert(error.message);
            submitBtn.disabled = false;
        }
    });
</script>
</body>
</html>