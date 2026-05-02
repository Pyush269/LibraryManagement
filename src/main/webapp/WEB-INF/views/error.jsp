<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error | Library Management System</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700;800&display=swap" rel="stylesheet">
    <style>
        *, *::before, *::after { box-sizing: border-box; margin: 0; padding: 0; }
        :root {
            --bg: #0a0f1e; --card: rgba(255,255,255,0.04); --border: rgba(255,255,255,0.08);
            --accent: #6366f1; --red: #ef4444; --text: #f1f5f9; --muted: #94a3b8;
        }
        body {
            font-family: 'Inter', sans-serif; background: var(--bg); color: var(--text);
            min-height: 100vh; display: flex; align-items: center; justify-content: center;
            background-image: radial-gradient(ellipse at 50% 0%, rgba(239,68,68,0.08) 0%, transparent 60%);
        }
        .error-card {
            max-width: 560px; width: 90%;
            background: var(--card); border: 1px solid rgba(239,68,68,0.25);
            border-radius: 20px; padding: 3rem 2.5rem; text-align: center;
        }
        .error-icon { font-size: 4rem; margin-bottom: 1.5rem; }
        .error-title {
            font-size: 1.75rem; font-weight: 800; color: #f87171; margin-bottom: 0.75rem;
        }
        .error-message {
            color: var(--muted); font-size: 1rem; line-height: 1.7;
            background: rgba(239,68,68,0.08); border: 1px solid rgba(239,68,68,0.2);
            border-radius: 10px; padding: 1rem 1.25rem; margin: 1.25rem 0;
            font-family: monospace; font-size: 0.9rem; text-align: left;
        }
        .error-detail { color: var(--muted); font-size: 0.9rem; margin-bottom: 2rem; }
        .btn {
            display: inline-flex; align-items: center; gap: 6px;
            padding: 12px 24px; border-radius: 8px; text-decoration: none;
            font-size: 0.9rem; font-weight: 600; transition: all 0.2s;
        }
        .btn-primary {
            background: linear-gradient(135deg, #6366f1, #8b5cf6); color: white;
            box-shadow: 0 4px 15px rgba(99,102,241,0.3);
        }
        .btn-primary:hover { transform: translateY(-2px); box-shadow: 0 8px 25px rgba(99,102,241,0.5); }
        .btn-secondary {
            background: var(--card); border: 1px solid var(--border); color: var(--muted);
            margin-left: 0.75rem;
        }
        .btn-secondary:hover { color: var(--text); }
    </style>
</head>
<body>
    <div class="error-card">
        <div class="error-icon">⚠️</div>
        <h1 class="error-title">
            <c:choose>
                <c:when test="${not empty errorTitle}"><c:out value="${errorTitle}"/></c:when>
                <c:otherwise>Something Went Wrong</c:otherwise>
            </c:choose>
        </h1>

        <c:if test="${not empty errorDetail}">
            <p class="error-detail"><c:out value="${errorDetail}"/></p>
        </c:if>

        <c:if test="${not empty errorMessage}">
            <div class="error-message"><c:out value="${errorMessage}"/></div>
        </c:if>

        <a href="/" class="btn btn-primary">🏠 Go Home</a>
        <a href="javascript:history.back()" class="btn btn-secondary">← Go Back</a>
    </div>
</body>
</html>
