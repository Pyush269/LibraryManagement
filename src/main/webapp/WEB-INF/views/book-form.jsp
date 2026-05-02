<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle} | Library Management System</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700;800&display=swap" rel="stylesheet">
    <style>
        *, *::before, *::after { box-sizing: border-box; margin: 0; padding: 0; }
        :root {
            --bg-primary: #0a0f1e; --bg-card: rgba(255,255,255,0.04); --bg-card-hover: rgba(255,255,255,0.07);
            --border: rgba(255,255,255,0.08); --accent-primary: #6366f1; --accent-secondary: #8b5cf6;
            --accent-gold: #f59e0b; --accent-emerald: #10b981;
            --text-primary: #f1f5f9; --text-secondary: #94a3b8; --text-muted: #64748b;
            --transition: all 0.25s cubic-bezier(0.4, 0, 0.2, 1);
        }
        body { font-family: 'Inter', sans-serif; background: var(--bg-primary); color: var(--text-primary); min-height: 100vh; background-image: radial-gradient(ellipse at 20% 0%, rgba(99,102,241,0.12) 0%, transparent 50%), radial-gradient(ellipse at 80% 80%, rgba(139,92,246,0.06) 0%, transparent 50%); }
        .navbar { background: rgba(10,15,30,0.85); backdrop-filter: blur(20px); border-bottom: 1px solid var(--border); position: sticky; top: 0; z-index: 100; padding: 0 2rem; }
        .nav-inner { max-width: 1280px; margin: 0 auto; display: flex; align-items: center; justify-content: space-between; height: 68px; }
        .nav-logo { display: flex; align-items: center; gap: 10px; text-decoration: none; }
        .nav-logo-icon { width: 36px; height: 36px; background: linear-gradient(135deg, var(--accent-primary), var(--accent-secondary)); border-radius: 10px; display: flex; align-items: center; justify-content: center; font-size: 18px; }
        .nav-logo-text { font-size: 1.1rem; font-weight: 700; background: linear-gradient(135deg, #fff, #94a3b8); -webkit-background-clip: text; -webkit-text-fill-color: transparent; background-clip: text; }
        .nav-links { display: flex; align-items: center; gap: 4px; list-style: none; }
        .nav-links a { color: var(--text-secondary); text-decoration: none; font-size: 0.9rem; font-weight: 500; padding: 8px 14px; border-radius: 6px; transition: var(--transition); }
        .nav-links a:hover { color: var(--text-primary); background: var(--bg-card-hover); }
        .nav-links .nav-cta { background: linear-gradient(135deg, var(--accent-primary), var(--accent-secondary)); color: white; }
        .container { max-width: 800px; margin: 0 auto; padding: 0 2rem; }
        .page-header { padding: 3rem 0 2rem; }
        .page-header h1 { font-size: 2rem; font-weight: 800; background: linear-gradient(135deg, #fff 0%, #94a3b8 100%); -webkit-background-clip: text; -webkit-text-fill-color: transparent; background-clip: text; margin-bottom: 0.4rem; }
        .page-header p { color: var(--text-secondary); }
        .form-card { background: var(--bg-card); border: 1px solid var(--border); border-radius: 20px; padding: 2.5rem; margin-bottom: 3rem; }
        .form-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 1.5rem; }
        .full-width { grid-column: 1 / -1; }
        .form-group { }
        .form-label { display: block; font-size: 0.8rem; font-weight: 600; color: var(--text-secondary); margin-bottom: 8px; text-transform: uppercase; letter-spacing: 0.06em; }
        .form-control { width: 100%; padding: 12px 16px; background: rgba(255,255,255,0.04); border: 1px solid var(--border); border-radius: 8px; color: var(--text-primary); font-size: 0.95rem; font-family: inherit; transition: var(--transition); outline: none; }
        .form-control:focus { border-color: var(--accent-primary); background: rgba(99,102,241,0.06); box-shadow: 0 0 0 3px rgba(99,102,241,0.15); }
        .form-control::placeholder { color: var(--text-muted); }
        select.form-control option { background: #1e293b; color: var(--text-primary); }
        textarea.form-control { resize: vertical; min-height: 100px; }
        .field-error-msg { color: #f87171; font-size: 0.8rem; margin-top: 6px; }
        .btn { display: inline-flex; align-items: center; gap: 6px; padding: 12px 24px; border-radius: 8px; font-size: 0.925rem; font-weight: 600; font-family: inherit; cursor: pointer; border: none; text-decoration: none; transition: var(--transition); }
        .btn-primary { background: linear-gradient(135deg, var(--accent-primary), var(--accent-secondary)); color: white; box-shadow: 0 4px 15px rgba(99,102,241,0.3); }
        .btn-primary:hover { transform: translateY(-2px); box-shadow: 0 8px 25px rgba(99,102,241,0.5); }
        .btn-secondary { background: var(--bg-card); border: 1px solid var(--border); color: var(--text-secondary); }
        .btn-secondary:hover { border-color: rgba(99,179,237,0.4); color: var(--text-primary); }
        .form-actions { display: flex; gap: 1rem; align-items: center; margin-top: 2rem; }
        .alert { padding: 14px 18px; border-radius: 10px; font-size: 0.9rem; font-weight: 500; margin-bottom: 1.5rem; display: flex; align-items: center; gap: 10px; }
        .alert-danger { background: rgba(239,68,68,0.12); border: 1px solid rgba(239,68,68,0.3); color: #f87171; }
        .section-heading { font-size: 0.75rem; font-weight: 700; text-transform: uppercase; letter-spacing: 0.1em; color: var(--text-muted); margin-bottom: 1.5rem; }
        footer { margin-top: 4rem; border-top: 1px solid var(--border); padding: 2rem; text-align: center; color: var(--text-muted); font-size: 0.85rem; }
        @media (max-width: 600px) { .form-grid { grid-template-columns: 1fr; } }
    </style>
</head>
<body>
<nav class="navbar">
    <div class="nav-inner">
        <a href="/" class="nav-logo"><div class="nav-logo-icon">📚</div><span class="nav-logo-text">LibraryMS</span></a>
        <ul class="nav-links">
            <li><a href="/">Home</a></li>
            <li><a href="/authors">Authors</a></li>
            <li><a href="/books">Books</a></li>
            <li><a href="/books/join">Book–Author View</a></li>
            <li><a href="/books/new" class="nav-cta">+ Add Book</a></li>
        </ul>
    </div>
</nav>

<main>
<div class="container">
    <div class="page-header">
        <h1>
            <c:choose>
                <c:when test="${book.id != null}">✏️ Edit Book</c:when>
                <c:otherwise>➕ New Book</c:otherwise>
            </c:choose>
        </h1>
        <p>Fill in the details below to
            <c:choose>
                <c:when test="${book.id != null}">update this book's information.</c:when>
                <c:otherwise>add a new book to the library catalogue.</c:otherwise>
            </c:choose>
        </p>
    </div>

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger">⚠️ <c:out value="${errorMessage}"/></div>
    </c:if>

    <div class="form-card">
        <form:form action="${formAction}" method="post" modelAttribute="book">
            <form:hidden path="id"/>

            <p class="section-heading">Book Information</p>
            <div class="form-grid">
                <div class="form-group full-width">
                    <label class="form-label" for="title">Book Title *</label>
                    <form:input path="title" id="title" cssClass="form-control" placeholder="e.g. The Great Gatsby"/>
                    <form:errors path="title" cssClass="field-error-msg"/>
                </div>
                <div class="form-group">
                    <label class="form-label" for="genre">Genre *</label>
                    <form:input path="genre" id="genre" cssClass="form-control" placeholder="e.g. Dystopian Fiction"/>
                    <form:errors path="genre" cssClass="field-error-msg"/>
                </div>
                <div class="form-group">
                    <label class="form-label" for="publishedYear">Published Year *</label>
                    <form:input path="publishedYear" id="publishedYear" type="number" cssClass="form-control" placeholder="e.g. 1984"/>
                    <form:errors path="publishedYear" cssClass="field-error-msg"/>
                </div>
                <div class="form-group">
                    <label class="form-label" for="isbn">ISBN *</label>
                    <form:input path="isbn" id="isbn" cssClass="form-control" placeholder="e.g. ISBN-9780451524935"/>
                    <form:errors path="isbn" cssClass="field-error-msg"/>
                </div>
                <div class="form-group">
                    <label class="form-label" for="price">Price (USD) *</label>
                    <form:input path="price" id="price" type="number" step="0.01" cssClass="form-control" placeholder="e.g. 12.99"/>
                    <form:errors path="price" cssClass="field-error-msg"/>
                </div>
                <div class="form-group full-width">
                    <label class="form-label" for="authorId">Author *</label>
                    <form:select path="author.id" id="authorId" cssClass="form-control">
                        <form:option value="" label="-- Select an Author --"/>
                        <c:forEach var="author" items="${authors}">
                            <form:option value="${author.id}" label="${author.name} (${author.nationality})"/>
                        </c:forEach>
                    </form:select>
                    <form:errors path="author" cssClass="field-error-msg"/>
                </div>
                <div class="form-group full-width">
                    <label class="form-label" for="description">Description</label>
                    <form:textarea path="description" id="description" cssClass="form-control" placeholder="A brief description of the book..."/>
                    <form:errors path="description" cssClass="field-error-msg"/>
                </div>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">
                    <c:choose>
                        <c:when test="${book.id != null}">💾 Save Changes</c:when>
                        <c:otherwise>✅ Add Book</c:otherwise>
                    </c:choose>
                </button>
                <a href="/books" class="btn btn-secondary">← Cancel</a>
            </div>
        </form:form>
    </div>
</div>
</main>

<footer><p>Library Management System &copy; 2024 &mdash; Built with Spring Boot, JPA &amp; JSP</p></footer>
</body>
</html>
