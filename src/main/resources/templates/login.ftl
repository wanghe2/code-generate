<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="Generator" content="EditPlus®">
    <meta name="Author" content="">
    <meta name="Keywords" content="">
    <meta name="Description" content="">
    <link rel="stylesheet" href="${ctx.contextPath}/static/css/login.css">
    <script src="${ctx.contextPath}/static/js/apiUrl.js"></script>
    <title>用户登录</title>
</head>
<body>
    <div class="login-container">
        <div class="login-header">
            <h1>用户登录</h1>
            <p>请输入您的姓名和密码以继续</p>
        </div>

        <form id="loginForm">
            <div class="form-group">
                <label for="username">姓名</label>
                <input type="text" id="username" name="username" placeholder="请输入您的姓名" required>
                <div class="error-message" id="usernameError">请输入有效的姓名</div>
            </div>

            <div class="form-group">
                <label for="password">密码</label>
                <input type="password" id="password" name="password" placeholder="请输入您的密码" required>
                <div class="error-message" id="passwordError">密码不能为空</div>
            </div>

            <button type="submit" class="submit-btn">登录</button>

            <div class="loading" id="loadingIndicator">
                <div class="spinner"></div>
                <p>正在验证，请稍候...</p>
            </div>

            <div class="success-message" id="successMessage">
                登录成功！正在跳转...
            </div>
        </form>
    </div>
    <script>
        // Cookie操作函数
        function setCookie(name, value, days) {
            let expires = "";
            if (days) {
                const date = new Date();
                date.setTime(date.getTime() + (days * 24 * 60 * 60 * 1000));
                expires = "; expires=" + date.toUTCString();
            }
            document.cookie = name + "=" + (value || "") + expires + "; path=/";
        }
        //表单提交的监听
        document.getElementById('loginForm').addEventListener('submit', function(e) {
            e.preventDefault();

            // 获取表单数据
            const username = document.getElementById('username').value.trim();
            const password = document.getElementById('password').value;

            // 重置错误消息
            document.getElementById('usernameError').style.display = 'none';
            document.getElementById('passwordError').style.display = 'none';

            // 简单验证
            let isValid = true;

            if (!username) {
                document.getElementById('usernameError').style.display = 'block';
                isValid = false;
            }

            if (!password) {
                document.getElementById('passwordError').style.display = 'block';
                isValid = false;
            }

            if (!isValid) return;

            // 显示加载指示器
            document.getElementById('loadingIndicator').style.display = 'block';

            // 准备发送到后端的数据
            const loginData = {
                name: username,
                password: password
            };
            // 发送登录请求
            fetch(LOGIN_API, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(loginData)
            })
                .then(response => {
                    // 隐藏加载指示器
                    document.getElementById('loadingIndicator').style.display = 'none';

                    if (!response.ok) {
                        throw new Error('网络响应不正常');
                    }
                    return response.json();
                })
                .then(data => {
                    // 根据后端返回的数据处理登录结果
                    if (data.success) {
                        // 登录成功
                        setCookie("userToken",data.data,10);
                        document.getElementById('successMessage').style.display = 'block';
                        // 可以在这里添加跳转逻辑，例如：
                        setTimeout(() => { window.location.href = '${ctx.contextPath}/home/page'; }, 1500);
                    } else {
                        // 登录失败，显示错误信息
                        alert('登录失败: ' + (data.message || '用户名或密码错误'));
                    }
                })
                .catch(error => {
                    // 隐藏加载指示器
                    document.getElementById('loadingIndicator').style.display = 'none';

                    // 处理网络错误
                    console.error('登录请求错误:', error);
                    alert('登录请求失败，请检查网络连接或稍后重试');
                });
        });

        // 实时验证输入
        document.getElementById('username').addEventListener('input', function() {
            if (this.value.trim()) {
                document.getElementById('usernameError').style.display = 'none';
            }
        });

        document.getElementById('password').addEventListener('input', function() {
            if (this.value) {
                document.getElementById('passwordError').style.display = 'none';
            }
        });
    </script>
</body>
</html>
