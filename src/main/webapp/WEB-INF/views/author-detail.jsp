<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Author Details | Library Management System</title>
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
        body { font-family: 'Inter', sans-serif; background: var(--bg-primary); color: var(--text-primary); min-height: 100vh; background-image: radial-gradient(ellipse at 20% 0%, rgba(99,102,241,0.12) 0%, transparent 50%); }
        .navbar { background: rgba(10,15,30,0.85); backdrop-filter: blur(20px); border-bottom: 1px solid var(--border); position: sticky; top: 0; z-index: 100; padding: 0 2rem; }
        .nav-inner { max-width: 1280px; margin: 0 auto; display: flex; align-items: center; justify-content: space-between; height: 68px; }
        .nav-logo { display: flex; align-items: center; gap: 10px; text-decoration: none; }
        .nav-logo-icon { width: 36px; height: 36px; background: linear-gradient(135deg, var(--accent-primary), var(--accent-secondary)); border-radius: 10px; display: flex; align-items: center; justify-content: center; font-size: 18px; }
        .nav-logo-text { font-size: 1.1rem; font-weight: 700; background: linear-gradient(135deg, #fff, #94a3b8); -webkit-background-clip: text; -webkit-text-fill-color: transparent; background-clip: text; }
        .nav-links { display: flex; align-items: center; gap: 4px; list-style: none; }
        .nav-links a { color: var(--text-secondary); text-decoration: none; font-size: 0.9rem; font-weight: 500; padding: 8px 14px; border-radius: 6px; transition: var(--transition); }
        .nav-links a:hover { color: var(--text-primary); background: var(--bg-card-hover); }
        .nav-links .nav-cta { background: linear-gradient(135deg, var(--accent-primary), var(--accent-secondary)); color: white; }
        .container { max-width: 900px; margin: 0 auto; padding: 3rem 2rem; }
        .author-hero { display: flex; align-items: center; gap: 2rem; margin-bottom: 3rem; }
        .author-avatar-lg { width: 90px; height: 90px; border-radius: 50%; background: linear-gradient(135deg, var(--accent-primary), var(--accent-secondary)); display: flex; align-items: center; justify-content: center; font-size: 2.5rem; font-weight: 800; color: white; flex-shrink: 0; box-shadow: 0 0 40px rgba(99,102,241,0.3); }
        .author-hero-info h1 { font-size: 2rem; font-weight: 800; margin-bottom: 0.4rem; }
        .author-hero-meta { color: var(--text-secondary); font-size: 0.95rem; }
        .info-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 1.25rem; margin-bottom: 2rem; }
        .info-card { background: var(--bg-card); border: 1px solid var(--border); border-radius: 12px; padding: 1.25rem 1.5rem; }
        .info-card-label { font-size: 0.75rem; font-weight: 600; text-transform: uppercase; letter-spacing: 0.08em; color: var(--text-muted); margin-bottom: 6px; }
        .info-card-value { font-size: 1rem; font-weight: 600; color: var(--text-primary); }
        .bio-card { background: var(--bg-card); border: 1px solid var(--border); border-radius: 12px; padding: 1.5rem; margin-bottom: 2rem; }
        .bio-card-title { font-size: 0.85rem; font-weight: 700; text-transform: uppercase; letter-spacing: 0.08em; color: var(--text-muted); margin-bottom: 1rem; }
        .bio-text { color: var(--text-secondary); line-height: 1.7; }
        .books-section h2 { font-size: 1.2rem; font-weight: 700; margin-bottom: 1rem; }
        .book-item { background: var(--bg-card); border: 1px solid var(--border); border-radius: 10px; padding: 1rem 1.25rem; margin-bottom: 0.75rem; display: flex; align-items: center; gap: 12px; transition: var(--transition); }
        .book-item:hover { background: var(--bg-card-hover); border-color: rgba(99,179,237,0.3); }
        .book-icon { font-size: 1.4rem; }
        .book-title { font-weight: 600; font-size: 0.95rem; }
        .book-meta { font-size: 0.82rem; color: var(--text-muted); }
        .badge { display: inline-flex; align-items: center; padding: 3px 10px; border-radius: 999px; font-size: 0.75rem; font-weight: 600; }
        .badge-gold { background: rgba(245,158,11,0.15); color: #fbbf24; border: 1px solid rgba(245,158,11,0.25); }
        .btn { display: inline-flex; align-items: center; gap: 6px; padding: 10px 20px; border-radius: 8px; font-size: 0.875rem; font-weight: 600; font-family: inherit; cursor: pointer; border: none; text-decoration: none; transition: var(--transition); }
        .btn-warning { background: linear-gradient(135deg, var(--accent-gold), #d97706); color: white; }
        .btn-warning:hover { transform: translateY(-1px); }
        .btn-secondary { background: var(--bg-card); border: 1px solid var(--border); color: var(--text-secondary); }
        .btn-secondary:hover { color: var(--text-primary); }
        .actions { display: flex; gap: 1rem; margin-top: 2.5rem; }
        footer { margin-top: 6rem; border-top: 1px solid var(--border); padding: 2rem; text-align: center; color: var(--text-muted); font-size: 0.85rem; }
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
            <li><a href="/authors/new" class="nav-cta">+ Add Author</a></li>
        </ul>
    </div>
</nav>

<main>
<div class="container">
    <div class="author-hero">
        <div class="author-avatar-lg">${author.name.charAt(0)}</div>
        <div class="author-hero-info">
            <h1><c:out value="${author.name}"/></h1>
            <p class="author-hero-meta">
                <span class="badge badge-gold"><c:out value="${author.nationality}"/></span>
                &nbsp; Born: ${author.birthYear} &nbsp;&bull;&nbsp;
                <c:out value="${author.email}"/>
            </p>
        </div>
    </div>

    <div class="info-grid">
        <div class="info-card">
            <div class="info-card-label">Nationality</div>
            <div class="info-card-value"><c:out value="${author.nationality}"/></div>
        </div>
        <div class="info-card">
            <div class="info-card-label">Birth Year</div>
            <div class="info-card-value">${author.birthYear}</div>
        </div>
        <div class="info-card">
            <div class="info-card-label">Email</div>
            <div class="info-card-value"><c:out value="${author.email}"/></div>
        </div>
        <div class="info-card">
            <div class="info-card-label">Books in Library</div>
            <div class="info-card-value">${author.books.size()} books</div>
        </div>
    </div>

    <c:if test="${not empty author.biography}">
    <div class="bio-card">
        <div class="bio-card-title">Biography</div>
        <p class="bio-text"><c:out value="${author.biography}"/></p>
    </div>
    </c:if>

    <div class="books-section">
        <h2>📚 Books by <c:out value="${author.name}"/></h2>
        <c:choose>
            <c:when test="${empty author.books}">
                <p style="color:var(--text-muted);">No books linked to this author yet.</p>
            </c:when>
            <c:otherwise>
                <c:forEach var="book" items="${author.books}">
                    <div class="book-item">
                        <span class="book-icon">📖</span>
                        <div>
                            <div class="book-title"><c:out value="${book.title}"/></div>
                            <div class="book-meta"><c:out value="${book.genre}"/> &bull; ${book.publishedYear} &bull; $${book.price}</div>
                        </div>
                    </div>
                </c:forEach>
            </c:otherwise>
        </c:choose>
    </div>

    <div class="actions">
        <a href="/authors/edit/${author.id}" class="btn btn-warning">✏️ Edit Author</a>
        <a href="/authors" class="btn btn-secondary">← Back to Authors</a>
    </div>
</div>
</main>

<footer><p>Library Management System &copy; 2024 &mdash; Built with Spring Boot, JPA &amp; JSP</p></footer>
</body>
</html>
