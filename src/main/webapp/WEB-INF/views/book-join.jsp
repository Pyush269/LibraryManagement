<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="Books with Author Details - Inner Join View">
    <title>Book–Author Join View | Library Management System</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700;800&display=swap" rel="stylesheet">
    <style>
        *, *::before, *::after { box-sizing: border-box; margin: 0; padding: 0; }
        :root {
            --bg-primary: #0a0f1e; --bg-card: rgba(255,255,255,0.04); --bg-card-hover: rgba(255,255,255,0.07);
            --border: rgba(255,255,255,0.08); --border-hover: rgba(6,182,212,0.4);
            --accent-primary: #6366f1; --accent-secondary: #8b5cf6;
            --accent-gold: #f59e0b; --accent-emerald: #10b981; --accent-cyan: #06b6d4;
            --text-primary: #f1f5f9; --text-secondary: #94a3b8; --text-muted: #64748b;
            --transition: all 0.25s cubic-bezier(0.4, 0, 0.2, 1);
        }
        body { font-family: 'Inter', sans-serif; background: var(--bg-primary); color: var(--text-primary); min-height: 100vh; background-image: radial-gradient(ellipse at 50% 0%, rgba(6,182,212,0.08) 0%, transparent 50%); }
        .navbar { background: rgba(10,15,30,0.85); backdrop-filter: blur(20px); border-bottom: 1px solid var(--border); position: sticky; top: 0; z-index: 100; padding: 0 2rem; }
        .nav-inner { max-width: 1280px; margin: 0 auto; display: flex; align-items: center; justify-content: space-between; height: 68px; }
        .nav-logo { display: flex; align-items: center; gap: 10px; text-decoration: none; }
        .nav-logo-icon { width: 36px; height: 36px; background: linear-gradient(135deg, var(--accent-primary), var(--accent-secondary)); border-radius: 10px; display: flex; align-items: center; justify-content: center; font-size: 18px; }
        .nav-logo-text { font-size: 1.1rem; font-weight: 700; background: linear-gradient(135deg, #fff, #94a3b8); -webkit-background-clip: text; -webkit-text-fill-color: transparent; background-clip: text; }
        .nav-links { display: flex; align-items: center; gap: 4px; list-style: none; }
        .nav-links a { color: var(--text-secondary); text-decoration: none; font-size: 0.9rem; font-weight: 500; padding: 8px 14px; border-radius: 6px; transition: var(--transition); }
        .nav-links a:hover, .nav-links a.active { color: var(--text-primary); background: var(--bg-card-hover); }
        .nav-links .nav-cta { background: linear-gradient(135deg, var(--accent-primary), var(--accent-secondary)); color: white; }
        .nav-links .nav-cta:hover { opacity: 0.9; transform: translateY(-1px); }
        .container { max-width: 1280px; margin: 0 auto; padding: 0 2rem; }
        .page-header { padding: 3rem 0 2rem; }
        .page-header h1 { font-size: 2.25rem; font-weight: 800; background: linear-gradient(135deg, #22d3ee, #818cf8); -webkit-background-clip: text; -webkit-text-fill-color: transparent; background-clip: text; margin-bottom: 0.4rem; }
        .page-header p { color: var(--text-secondary); }
        .query-box { background: rgba(6,182,212,0.06); border: 1px solid rgba(6,182,212,0.2); border-radius: 12px; padding: 1.25rem 1.5rem; margin-bottom: 2rem; }
        .query-box-title { font-size: 0.75rem; font-weight: 700; text-transform: uppercase; letter-spacing: 0.08em; color: #22d3ee; margin-bottom: 0.75rem; }
        .query-code { font-family: 'Courier New', monospace; font-size: 0.85rem; color: #c7d2fe; line-height: 1.6; white-space: pre-wrap; }
        .dto-note { background: rgba(16,185,129,0.07); border: 1px solid rgba(16,185,129,0.2); border-radius: 10px; padding: 0.9rem 1.25rem; margin-bottom: 2rem; font-size: 0.875rem; color: #34d399; }
        .dto-note strong { font-weight: 700; }
        .table-wrapper { overflow-x: auto; border-radius: 16px; border: 1px solid rgba(6,182,212,0.2); }
        table { width: 100%; border-collapse: collapse; font-size: 0.9rem; }
        thead { background: rgba(6,182,212,0.08); }
        thead th { padding: 14px 20px; text-align: left; font-size: 0.75rem; font-weight: 600; text-transform: uppercase; letter-spacing: 0.08em; color: #22d3ee; border-bottom: 1px solid rgba(6,182,212,0.15); }
        tbody tr { border-bottom: 1px solid var(--border); transition: var(--transition); }
        tbody tr:last-child { border-bottom: none; }
        tbody tr:hover { background: rgba(6,182,212,0.04); }
        tbody td { padding: 14px 20px; color: var(--text-primary); vertical-align: middle; }
        .td-muted { color: var(--text-secondary); }
        .badge { display: inline-flex; align-items: center; padding: 3px 10px; border-radius: 999px; font-size: 0.75rem; font-weight: 600; }
        .badge-gold { background: rgba(245,158,11,0.15); color: #fbbf24; border: 1px solid rgba(245,158,11,0.25); }
        .badge-cyan { background: rgba(6,182,212,0.15); color: #22d3ee; border: 1px solid rgba(6,182,212,0.25); }
        .badge-indigo { background: rgba(99,102,241,0.15); color: #818cf8; border: 1px solid rgba(99,102,241,0.25); }
        .price-chip { font-family: monospace; font-size: 0.9rem; font-weight: 700; color: #34d399; }
        .row-num { color: var(--text-muted); font-family: monospace; }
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
            <li><a href="/books/join" class="active">Book–Author View</a></li>
            <li><a href="/authors/new" class="nav-cta">+ Add Author</a></li>
            <li><a href="/books/new" class="nav-cta" style="margin-left:4px;">+ Add Book</a></li>
        </ul>
    </div>
</nav>

<main>
<div class="container">
    <div class="page-header">
        <h1>🔗 Book–Author Inner Join</h1>
        <p>Combined view of all books with their author details — fetched using a custom JPQL INNER JOIN query.</p>
    </div>

    <div class="query-box">
        <div class="query-box-title">📋 JPQL Inner Join Query (Repository Layer)</div>
        <pre class="query-code">SELECT new com.library.dto.BookAuthorDTO(
       b.title, b.genre, b.publishedYear, b.isbn, b.price, a.name, a.nationality)
FROM Book b INNER JOIN b.author a
ORDER BY a.name, b.title</pre>
    </div>

    <%-- FIX: Note explaining DTO vs raw Object[] --%>
    <div class="dto-note">
        ✅ <strong>Type-Safe DTO:</strong> This view uses <code>BookAuthorDTO</code> objects —
        properties are accessed by name (<code>item.title</code>, <code>item.authorName</code>)
        instead of fragile positional indices like <code>row[0]</code>, <code>row[1]</code>.
    </div>

    <div class="table-wrapper">
        <%-- FIX: All JSP EL now uses named DTO properties, not raw Object[] array indices --%>
        <table id="joinTable">
            <thead>
                <tr>
                    <th>#</th>
                    <th>Book Title</th>
                    <th>Genre</th>
                    <th>Year</th>
                    <th>ISBN</th>
                    <th>Price</th>
                    <th>Author Name</th>
                    <th>Nationality</th>
                </tr>
            </thead>
            <tbody>
                <c:choose>
                    <c:when test="${empty joinData}">
                        <tr>
                            <td colspan="8" style="text-align:center;padding:3rem;color:var(--text-muted);">
                                No data found. Add authors and books to see the join results.
                            </td>
                        </tr>
                    </c:when>
                    <c:otherwise>
                        <c:forEach var="item" items="${joinData}" varStatus="status">
                            <tr>
                                <td class="row-num">${status.count}</td>
                                <%-- FIX: Named property access ${item.title} instead of ${row[0]} --%>
                                <td style="font-weight:600;"><c:out value="${item.title}"/></td>
                                <td><span class="badge badge-gold"><c:out value="${item.genre}"/></span></td>
                                <td class="td-muted">${item.publishedYear}</td>
                                <td class="td-muted" style="font-family:monospace;font-size:0.82rem;"><c:out value="${item.isbn}"/></td>
                                <td><span class="price-chip">$${item.price}</span></td>
                                <td><span class="badge badge-indigo"><c:out value="${item.authorName}"/></span></td>
                                <td><span class="badge badge-cyan"><c:out value="${item.nationality}"/></span></td>
                            </tr>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </tbody>
        </table>
    </div>

    <p style="margin-top:1rem;color:var(--text-muted);font-size:0.85rem;">
        Total records: <strong style="color:var(--text-secondary);">${joinData.size()}</strong>
        &mdash; Results ordered by author name, then book title.
    </p>
</div>
</main>

<footer><p>Library Management System &copy; 2024 &mdash; Built with Spring Boot, JPA &amp; JSP</p></footer>
</body>
</html>
