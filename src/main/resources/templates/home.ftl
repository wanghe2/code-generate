<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>代码生成器</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        body {
            background: linear-gradient(135deg, #6a11cb 0%, #2575fc 100%);
            min-height: 100vh;
            padding: 20px;
            color: #333;
        }

        .container {
            max-width: 1200px;
            margin: 0 auto;
        }

        header {
            text-align: center;
            margin-bottom: 30px;
            color: white;
        }

        h1 {
            font-size: 2.5rem;
            margin-bottom: 10px;
            text-shadow: 0 2px 4px rgba(0, 0, 0, 0.2);
        }

        .subtitle {
            font-size: 1.2rem;
            opacity: 0.9;
        }

        .main-content {
            display: grid;
            grid-template-columns: 1fr 2fr;
            gap: 30px;
        }

        @media (max-width: 900px) {
            .main-content {
                grid-template-columns: 1fr;
            }
        }

        .card {
            background-color: white;
            border-radius: 12px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.15);
            padding: 25px;
            height: fit-content;
        }

        .card h2 {
            color: #444;
            margin-bottom: 20px;
            padding-bottom: 15px;
            border-bottom: 1px solid #eee;
        }

        .btn-primary {
            background: linear-gradient(to right, #6a11cb, #2575fc);
            color: white;
            border: none;
            padding: 14px 24px;
            font-size: 1rem;
            border-radius: 8px;
            cursor: pointer;
            transition: all 0.3s ease;
            box-shadow: 0 4px 15px rgba(106, 17, 203, 0.3);
            display: flex;
            align-items: center;
            justify-content: center;
            gap: 8px;
            width: 100%;
        }

        .btn-primary:hover {
            transform: translateY(-3px);
            box-shadow: 0 7px 20px rgba(106, 17, 203, 0.4);
        }

        .btn-primary:active {
            transform: translateY(1px);
        }

        .btn-primary i {
            font-size: 1.2rem;
        }

        .file-list {
            list-style: none;
        }

        .file-item {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 15px;
            border-bottom: 1px solid #f0f0f0;
            transition: background-color 0.2s;
        }

        .file-item:hover {
            background-color: #f9f9f9;
        }

        .file-info {
            display: flex;
            align-items: center;
            gap: 12px;
            flex: 1;
        }

        .file-icon {
            color: #6a11cb;
            font-size: 1.5rem;
        }

        .file-path {
            color: #555;
            font-size: 0.95rem;
            word-break: break-all;
        }

        .btn-download {
            background: #f0f0f0;
            color: #333;
            border: none;
            padding: 8px 16px;
            border-radius: 6px;
            cursor: pointer;
            transition: all 0.2s;
            display: flex;
            align-items: center;
            gap: 5px;
            white-space: nowrap;
        }

        .btn-download:hover {
            background: #e0e0e0;
            transform: translateY(-2px);
        }

        .empty-state {
            text-align: center;
            padding: 30px;
            color: #888;
        }

        .empty-state i {
            font-size: 3rem;
            margin-bottom: 15px;
            color: #ccc;
        }

        /* 模态框样式 */
        .modal {
            display: none;
            position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background-color: rgba(0, 0, 0, 0.6);
            z-index: 1000;
            justify-content: center;
            align-items: center;
        }

        .modal-content {
            background-color: white;
            border-radius: 12px;
            width: 90%;
            max-width: 500px;
            padding: 30px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.3);
            animation: modalAppear 0.3s ease-out;
        }

        @keyframes modalAppear {
            from {
                opacity: 0;
                transform: translateY(-50px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }

        .modal-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 25px;
            padding-bottom: 15px;
            border-bottom: 1px solid #eee;
        }

        .modal-title {
            font-size: 1.5rem;
            color: #333;
        }

        .close-btn {
            background: none;
            border: none;
            font-size: 1.8rem;
            cursor: pointer;
            color: #888;
            transition: color 0.2s;
        }

        .close-btn:hover {
            color: #333;
        }

        .form-group {
            margin-bottom: 20px;
            text-align: left;
        }

        label {
            display: block;
            margin-bottom: 8px;
            color: #555;
            font-weight: 500;
        }

        .required::after {
            content: " *";
            color: #e74c3c;
        }

        input {
            width: 100%;
            padding: 12px 15px;
            border: 1px solid #ddd;
            border-radius: 8px;
            font-size: 1rem;
            transition: border 0.3s;
        }

        input:focus {
            border-color: #6a11cb;
            outline: none;
            box-shadow: 0 0 0 2px rgba(106, 17, 203, 0.2);
        }

        .error-message {
            color: #e74c3c;
            font-size: 0.9rem;
            margin-top: 5px;
            display: none;
        }

        .form-actions {
            display: flex;
            justify-content: flex-end;
            gap: 15px;
            margin-top: 25px;
        }

        .btn-secondary {
            background: #f0f0f0;
            color: #333;
            border: none;
            padding: 12px 24px;
            border-radius: 8px;
            cursor: pointer;
            transition: background 0.3s;
        }

        .btn-secondary:hover {
            background: #e0e0e0;
        }

        .btn-submit {
            background: linear-gradient(to right, #6a11cb, #2575fc);
            color: white;
            border: none;
            padding: 12px 24px;
            border-radius: 8px;
            cursor: pointer;
            transition: all 0.3s;
        }

        .btn-submit:hover {
            opacity: 0.9;
            transform: translateY(-2px);
        }

        .btn-submit:disabled {
            background: #cccccc;
            cursor: not-allowed;
            transform: none;
        }

        .loading {
            display: none;
            text-align: center;
            margin-top: 20px;
        }

        .spinner {
            border: 4px solid rgba(0, 0, 0, 0.1);
            border-left-color: #6a11cb;
            border-radius: 50%;
            width: 30px;
            height: 30px;
            animation: spin 1s linear infinite;
            margin: 0 auto;
        }

        @keyframes spin {
            to {
                transform: rotate(360deg);
            }
        }

        .success-message {
            color: #27ae60;
            margin-top: 15px;
            display: none;
        }

        .stats {
            display: flex;
            justify-content: space-between;
            margin-top: 20px;
            color: #666;
            font-size: 0.9rem;
        }
    </style>


    <#--    <link rel="stylesheet" href="${ctx.contextPath}/static/css/generate.css">-->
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
                <div>已生成: <span id="fileCount">8</span> 个文件</div>
                <div>上次更新: <span id="lastUpdate">今天</span></div>
            </div>
        </div>

        <div class="card">
            <h2>生成的文件列表</h2>
            <ul class="file-list" id="fileList">
                <div class="empty-state">
                    <i class="far fa-folder-open"></i>
                    <p>暂无生成的文件</p>
                </div>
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
    const fileCount = document.getElementById('fileCount');

    fileCount.textContent = 9;
    // 下载文件函数
    function downloadFile(fileId) {
        const file = sampleFiles.find(f => f.id == fileId);
        if (file) {
            alert(`开始下载: ` + fileId);
            // 在实际应用中，这里会调用下载API
            // window.location.href = `/api/download/`+fileId;
        }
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

            if (response.ok) {
                // 显示成功消息
                loading.style.display = 'none';
                successMessage.style.display = 'block';
                // 2秒后关闭模态框
                setTimeout(() => {
                    closeModal();
                }, 2000);
            } else {
                throw new Error('API调用失败');
            }
        } catch (error) {
            console.error('Error:', error);
            loading.style.display = 'none';
            alert('代码生成失败，请稍后重试');
            submitBtn.disabled = false;
        }
    });
</script>
</body>
</html>