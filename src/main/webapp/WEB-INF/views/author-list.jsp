<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="Browse all authors in the Library Management System">
    <title>Authors | Library Management System</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700;800&display=swap" rel="stylesheet">
    <style>
        *, *::before, *::after { box-sizing: border-box; margin: 0; padding: 0; }
        :root {
            --bg-primary: #0a0f1e; --bg-card: rgba(255,255,255,0.04); --bg-card-hover: rgba(255,255,255,0.07);
            --border: rgba(255,255,255,0.08); --border-hover: rgba(99,179,237,0.4);
            --accent-primary: #6366f1; --accent-secondary: #8b5cf6; --accent-emerald: #10b981;
            --accent-gold: #f59e0b; --accent-red: #ef4444;
            --text-primary: #f1f5f9; --text-secondary: #94a3b8; --text-muted: #64748b;
            --transition: all 0.25s cubic-bezier(0.4, 0, 0.2, 1);
        }
        body { font-family: 'Inter', sans-serif; background: var(--bg-primary); color: var(--text-primary); min-height: 100vh; background-image: radial-gradient(ellipse at 20% 0%, rgba(99,102,241,0.12) 0%, transparent 50%); }
        .navbar { background: rgba(10,15,30,0.85); backdrop-filter: blur(20px); border-bottom: 1px solid var(--border); position: sticky; top: 0; z-index: 100; padding: 0 2rem; }
        .nav-inner { max-width: 1280px; margin: 0 auto; display: flex; align-items: center; justify-content: space-between; height: 68px; }
        .nav-logo { display: flex; align-items: center; gap: 10px; text-decoration: none; }
        .nav-logo-icon { width: 36px; height: 36px; background: linear-gradient(135deg, var(--accent-primary), var(--accent-secondary)); border-radius: 10px; display: flex; align-items: center; justify-content: center; font-size: 18px; }
        .nav-logo-text { font-size: 1.1rem; font-weight: 700; background: linear-gradient(135deg, #fff, #94a3b8); -webkit-background-clip: text; -webkit-text-fill-color: transparent; background-clip: text; }
        .nav-links { display: flex; align-items: center; gap: 4px; list-style: none; }
        .nav-links a { color: var(--text-secondary); text-decoration: none; font-size: 0.9rem; font-weight: 500; padding: 8px 14px; border-radius: 6px; transition: var(--transition); }
        .nav-links a:hover, .nav-links a.active { color: var(--text-primary); background: var(--bg-card-hover); }
        .nav-links .nav-cta { background: linear-gradient(135deg, var(--accent-primary), var(--accent-secondary)); color: white; border-radius: 6px; padding: 8px 16px; }
        .nav-links .nav-cta:hover { opacity: 0.9; transform: translateY(-1px); }
        .container { max-width: 1280px; margin: 0 auto; padding: 0 2rem; }
        .page-header { padding: 3rem 0 2rem; }
        .page-header-row { display: flex; align-items: flex-end; justify-content: space-between; flex-wrap: wrap; gap: 1rem; }
        .page-header h1 { font-size: 2.25rem; font-weight: 800; background: linear-gradient(135deg, #fff 0%, #94a3b8 100%); -webkit-background-clip: text; -webkit-text-fill-color: transparent; background-clip: text; margin-bottom: 0.4rem; }
        .page-header p { color: var(--text-secondary); }
        .btn { display: inline-flex; align-items: center; gap: 6px; padding: 10px 20px; border-radius: 8px; font-size: 0.875rem; font-weight: 600; font-family: inherit; cursor: pointer; border: none; text-decoration: none; transition: var(--transition); }
        .btn-primary { background: linear-gradient(135deg, var(--accent-primary), var(--accent-secondary)); color: white; box-shadow: 0 4px 15px rgba(99,102,241,0.3); }
        .btn-primary:hover { transform: translateY(-2px); box-shadow: 0 8px 25px rgba(99,102,241,0.5); }
        .btn-warning { background: linear-gradient(135deg, var(--accent-gold), #d97706); color: white; }
        .btn-warning:hover { transform: translateY(-1px); }
        .btn-sm { padding: 6px 12px; font-size: 0.8rem; }
        .alert { padding: 14px 18px; border-radius: 10px; font-size: 0.9rem; font-weight: 500; margin-bottom: 1.5rem; display: flex; align-items: center; gap: 10px; }
        .alert-success { background: rgba(16,185,129,0.12); border: 1px solid rgba(16,185,129,0.3); color: #34d399; }
        .alert-danger { background: rgba(239,68,68,0.12); border: 1px solid rgba(239,68,68,0.3); color: #f87171; }
        .table-wrapper { overflow-x: auto; border-radius: 16px; border: 1px solid var(--border); }
        table { width: 100%; border-collapse: collapse; font-size: 0.9rem; }
        thead { background: rgba(99,102,241,0.08); }
        thead th { padding: 14px 20px; text-align: left; font-size: 0.75rem; font-weight: 600; text-transform: uppercase; letter-spacing: 0.08em; color: var(--text-secondary); border-bottom: 1px solid var(--border); }
        tbody tr { border-bottom: 1px solid var(--border); transition: var(--transition); }
        tbody tr:last-child { border-bottom: none; }
        tbody tr:hover { background: var(--bg-card-hover); }
        tbody td { padding: 14px 20px; color: var(--text-primary); vertical-align: middle; }
        .td-muted { color: var(--text-secondary); }
        .badge { display: inline-flex; align-items: center; padding: 3px 10px; border-radius: 999px; font-size: 0.75rem; font-weight: 600; }
        .badge-indigo { background: rgba(99,102,241,0.15); color: #818cf8; border: 1px solid rgba(99,102,241,0.25); }
        .badge-emerald { background: rgba(16,185,129,0.15); color: #34d399; border: 1px solid rgba(16,185,129,0.25); }
        .author-avatar { width: 38px; height: 38px; border-radius: 50%; background: linear-gradient(135deg, var(--accent-primary), var(--accent-secondary)); display: flex; align-items: center; justify-content: center; font-weight: 700; font-size: 0.9rem; color: white; flex-shrink: 0; }
        .author-cell { display: flex; align-items: center; gap: 12px; }
        .empty-state { text-align: center; padding: 5rem 2rem; color: var(--text-muted); }
        .empty-state-icon { font-size: 4rem; margin-bottom: 1rem; }
        .empty-state h3 { font-size: 1.3rem; font-weight: 600; color: var(--text-secondary); margin-bottom: 0.5rem; }
        footer { margin-top: 6rem; border-top: 1px solid var(--border); padding: 2rem; text-align: center; color: var(--text-muted); font-size: 0.85rem; }
        .actions-col { display: flex; gap: 6px; }
    </style>
</head>
<body>
<nav class="navbar">
    <div class="nav-inner">
        <a href="/" class="nav-logo"><div class="nav-logo-icon">📚</div><span class="nav-logo-text">LibraryMS</span></a>
        <ul class="nav-links">
            <li><a href="/">Home</a></li>
            <li><a href="/authors" class="active">Authors</a></li>
            <li><a href="/books">Books</a></li>
            <li><a href="/books/join">Book–Author View</a></li>
            <li><a href="/authors/new" class="nav-cta">+ Add Author</a></li>
            <li><a href="/books/new" class="nav-cta" style="margin-left:4px;">+ Add Book</a></li>
        </ul>
    </div>
</nav>

<main>
<div class="container">
    <div class="page-header">
        <div class="page-header-row">
            <div>
                <h1>👤 Authors</h1>
                <p>Manage your author collection — <strong><c:out value="${authors.size()}"/></strong> authors found</p>
            </div>
            <a href="/authors/new" class="btn btn-primary">+ Add New Author</a>
        </div>
    </div>

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">✅ <c:out value="${successMessage}"/></div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger">⚠️ <c:out value="${errorMessage}"/></div>
    </c:if>

    <c:choose>
        <c:when test="${empty authors}">
            <div class="empty-state">
                <div class="empty-state-icon">👤</div>
                <h3>No Authors Yet</h3>
                <p>Get started by adding your first author to the library.</p>
                <a href="/authors/new" class="btn btn-primary" style="margin-top:1.5rem;">Add First Author</a>
            </div>
        </c:when>
        <c:otherwise>
            <div class="table-wrapper">
                <table id="authorsTable">
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Author</th>
                            <th>Nationality</th>
                            <th>Birth Year</th>
                            <th>Email</th>
                            <th>Books</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="author" items="${authors}" varStatus="status">
                            <tr>
                                <td class="td-muted">${status.count}</td>
                                <td>
                                    <div class="author-cell">
                                        <div class="author-avatar">
                                            <c:out value="${author.name.charAt(0)}"/>
                                        </div>
                                        <div>
                                            <div style="font-weight:600;"><c:out value="${author.name}"/></div>
                                            <div style="font-size:0.8rem;color:var(--text-muted);"><c:out value="${author.biography}" escapeXml="true"/></div>
                                        </div>
                                    </div>
                                </td>
                                <td><span class="badge badge-indigo"><c:out value="${author.nationality}"/></span></td>
                                <td class="td-muted">${author.birthYear}</td>
                                <td class="td-muted" style="font-size:0.85rem;"><c:out value="${author.email}"/></td>
                                <td><span class="badge badge-emerald">${author.books.size()} books</span></td>
                                <td>
                                    <div class="actions-col">
                                        <a href="/authors/edit/${author.id}" class="btn btn-warning btn-sm">✏️ Edit</a>
                                        <a href="/authors/${author.id}" class="btn btn-sm" style="background:rgba(99,102,241,0.15);color:#818cf8;border:1px solid rgba(99,102,241,0.25);">👁 View</a>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </c:otherwise>
    </c:choose>
</div>
</main>

<footer><p>Library Management System &copy; 2024 &mdash; Built with Spring Boot, JPA &amp; JSP</p></footer>
</body>
</html>
