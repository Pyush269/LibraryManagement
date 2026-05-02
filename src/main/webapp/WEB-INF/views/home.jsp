<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="Library Management System - Manage your Books and Authors collection">
    <title>Library Management System - Home</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700;800;900&display=swap" rel="stylesheet">
    <style>
        *, *::before, *::after { box-sizing: border-box; margin: 0; padding: 0; }
        :root {
            --bg-primary: #0a0f1e;
            --bg-card: rgba(255,255,255,0.04);
            --bg-card-hover: rgba(255,255,255,0.07);
            --border: rgba(255,255,255,0.08);
            --border-hover: rgba(99,179,237,0.4);
            --accent-primary: #6366f1;
            --accent-secondary: #8b5cf6;
            --accent-gold: #f59e0b;
            --accent-emerald: #10b981;
            --accent-cyan: #06b6d4;
            --text-primary: #f1f5f9;
            --text-secondary: #94a3b8;
            --text-muted: #64748b;
            --transition: all 0.25s cubic-bezier(0.4, 0, 0.2, 1);
        }
        html { scroll-behavior: smooth; }
        body {
            font-family: 'Inter', sans-serif;
            background: var(--bg-primary);
            color: var(--text-primary);
            min-height: 100vh;
            background-image:
                radial-gradient(ellipse at 20% 0%, rgba(99,102,241,0.12) 0%, transparent 50%),
                radial-gradient(ellipse at 80% 0%, rgba(139,92,246,0.08) 0%, transparent 50%);
        }
        .navbar {
            background: rgba(10,15,30,0.85);
            backdrop-filter: blur(20px);
            border-bottom: 1px solid var(--border);
            position: sticky; top: 0; z-index: 100;
            padding: 0 2rem;
        }
        .nav-inner {
            max-width: 1280px; margin: 0 auto;
            display: flex; align-items: center; justify-content: space-between; height: 68px;
        }
        .nav-logo { display: flex; align-items: center; gap: 10px; text-decoration: none; }
        .nav-logo-icon {
            width: 36px; height: 36px;
            background: linear-gradient(135deg, var(--accent-primary), var(--accent-secondary));
            border-radius: 10px; display: flex; align-items: center; justify-content: center; font-size: 18px;
        }
        .nav-logo-text {
            font-size: 1.1rem; font-weight: 700;
            background: linear-gradient(135deg, #fff, #94a3b8);
            -webkit-background-clip: text; -webkit-text-fill-color: transparent; background-clip: text;
        }
        .nav-links { display: flex; align-items: center; gap: 4px; list-style: none; }
        .nav-links a {
            color: var(--text-secondary); text-decoration: none; font-size: 0.9rem;
            font-weight: 500; padding: 8px 14px; border-radius: 6px; transition: var(--transition);
        }
        .nav-links a:hover { color: var(--text-primary); background: var(--bg-card-hover); }
        .nav-links .nav-cta {
            background: linear-gradient(135deg, var(--accent-primary), var(--accent-secondary));
            color: white; border-radius: 6px; padding: 8px 16px;
        }
        .nav-links .nav-cta:hover { opacity: 0.9; transform: translateY(-1px); box-shadow: 0 4px 15px rgba(99,102,241,0.4); }

        /* HERO */
        .hero {
            text-align: center;
            padding: 8rem 2rem 5rem;
            position: relative;
        }
        .hero::before {
            content: '';
            position: absolute;
            top: 0; left: 50%; transform: translateX(-50%);
            width: 600px; height: 600px;
            background: radial-gradient(circle, rgba(99,102,241,0.1) 0%, transparent 70%);
            pointer-events: none;
        }
        .hero-badge {
            display: inline-flex; align-items: center; gap: 8px;
            background: rgba(99,102,241,0.12);
            border: 1px solid rgba(99,102,241,0.25);
            border-radius: 999px;
            padding: 6px 16px;
            font-size: 0.8rem; font-weight: 600; color: #818cf8;
            margin-bottom: 2rem;
            letter-spacing: 0.05em; text-transform: uppercase;
        }
        .hero h1 {
            font-size: clamp(2.5rem, 6vw, 4.5rem);
            font-weight: 900;
            line-height: 1.1;
            background: linear-gradient(135deg, #fff 0%, #c7d2fe 50%, #a5b4fc 100%);
            -webkit-background-clip: text; -webkit-text-fill-color: transparent; background-clip: text;
            margin-bottom: 1.5rem;
        }
        .hero p {
            font-size: 1.2rem; color: var(--text-secondary); max-width: 560px; margin: 0 auto 3rem;
            line-height: 1.7;
        }
        .hero-actions { display: flex; gap: 1rem; justify-content: center; flex-wrap: wrap; }
        .btn {
            display: inline-flex; align-items: center; gap: 8px;
            padding: 14px 28px; border-radius: 10px;
            font-size: 1rem; font-weight: 600; cursor: pointer; border: none;
            text-decoration: none; transition: var(--transition);
        }
        .btn-primary {
            background: linear-gradient(135deg, var(--accent-primary), var(--accent-secondary));
            color: white; box-shadow: 0 4px 20px rgba(99,102,241,0.4);
        }
        .btn-primary:hover { transform: translateY(-3px); box-shadow: 0 10px 30px rgba(99,102,241,0.5); }
        .btn-outline {
            background: var(--bg-card); border: 1px solid var(--border);
            color: var(--text-primary);
        }
        .btn-outline:hover { border-color: var(--border-hover); background: var(--bg-card-hover); transform: translateY(-2px); }

        /* STATS */
        .stats-strip {
            display: flex; justify-content: center; gap: 3rem;
            padding: 3rem 2rem;
            border-top: 1px solid var(--border);
            border-bottom: 1px solid var(--border);
            margin: 0 2rem;
        }
        .stat { text-align: center; }
        .stat-num {
            font-size: 2.25rem; font-weight: 800;
            background: linear-gradient(135deg, var(--accent-primary), var(--accent-cyan));
            -webkit-background-clip: text; -webkit-text-fill-color: transparent; background-clip: text;
        }
        .stat-label { font-size: 0.85rem; color: var(--text-muted); margin-top: 4px; font-weight: 500; }

        /* FEATURE CARDS */
        .features {
            max-width: 1200px; margin: 5rem auto; padding: 0 2rem;
        }
        .section-title {
            text-align: center;
            font-size: 2rem; font-weight: 800;
            background: linear-gradient(135deg, #fff, #94a3b8);
            -webkit-background-clip: text; -webkit-text-fill-color: transparent; background-clip: text;
            margin-bottom: 0.5rem;
        }
        .section-subtitle { text-align: center; color: var(--text-secondary); margin-bottom: 3rem; }
        .features-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(280px, 1fr)); gap: 1.5rem; }
        .feature-card {
            background: var(--bg-card);
            border: 1px solid var(--border);
            border-radius: 16px; padding: 2rem;
            text-decoration: none; color: inherit;
            transition: var(--transition);
            position: relative; overflow: hidden;
        }
        .feature-card::before {
            content: ''; position: absolute; top: 0; left: 0; right: 0; height: 2px;
            opacity: 0; transition: var(--transition);
        }
        .feature-card.indigo::before { background: linear-gradient(90deg, var(--accent-primary), var(--accent-secondary)); }
        .feature-card.emerald::before { background: linear-gradient(90deg, var(--accent-emerald), #0891b2); }
        .feature-card.gold::before { background: linear-gradient(90deg, var(--accent-gold), #f97316); }
        .feature-card.cyan::before { background: linear-gradient(90deg, var(--accent-cyan), #6366f1); }
        .feature-card:hover { border-color: var(--border-hover); background: var(--bg-card-hover); transform: translateY(-4px); box-shadow: 0 20px 40px rgba(0,0,0,0.3); }
        .feature-card:hover::before { opacity: 1; }
        .feature-icon {
            width: 52px; height: 52px; border-radius: 14px;
            display: flex; align-items: center; justify-content: center;
            font-size: 24px; margin-bottom: 1.25rem;
        }
        .feature-icon.indigo { background: rgba(99,102,241,0.15); }
        .feature-icon.emerald { background: rgba(16,185,129,0.15); }
        .feature-icon.gold { background: rgba(245,158,11,0.15); }
        .feature-icon.cyan { background: rgba(6,182,212,0.15); }
        .feature-title { font-size: 1.1rem; font-weight: 700; margin-bottom: 0.5rem; }
        .feature-desc { color: var(--text-secondary); font-size: 0.9rem; line-height: 1.6; margin-bottom: 1.25rem; }
        .feature-link {
            font-size: 0.85rem; font-weight: 600;
            display: inline-flex; align-items: center; gap: 4px;
        }
        .feature-link.indigo { color: #818cf8; }
        .feature-link.emerald { color: #34d399; }
        .feature-link.gold { color: #fbbf24; }
        .feature-link.cyan { color: #22d3ee; }
        footer {
            margin-top: 6rem; border-top: 1px solid var(--border);
            padding: 2rem; text-align: center; color: var(--text-muted); font-size: 0.85rem;
        }
    </style>
</head>
<body>

<nav class="navbar">
    <div class="nav-inner">
        <a href="/" class="nav-logo">
            <div class="nav-logo-icon">📚</div>
            <span class="nav-logo-text">LibraryMS</span>
        </a>
        <ul class="nav-links">
            <li><a href="/">Home</a></li>
            <li><a href="/authors">Authors</a></li>
            <li><a href="/books">Books</a></li>
            <li><a href="/books/join">Book–Author View</a></li>
            <li><a href="/authors/new" class="nav-cta">+ Add Author</a></li>
            <li><a href="/books/new" class="nav-cta" style="margin-left:4px;">+ Add Book</a></li>
        </ul>
    </div>
</nav>

<section class="hero">
    <div class="hero-badge">📖 Spring Boot &bull; JPA &bull; H2 &bull; JSP</div>
    <h1>Library Management<br>System</h1>
    <p>A full-stack application to manage Books and Authors with complete CRUD operations, inner-join views, and robust data validation.</p>
    <div class="hero-actions">
        <a href="/books" class="btn btn-primary">📚 Browse Books</a>
        <a href="/authors" class="btn btn-outline">👤 View Authors</a>
    </div>
</section>

<div class="stats-strip">
    <div class="stat">
        <div class="stat-num">10+</div>
        <div class="stat-label">Sample Authors</div>
    </div>
    <div class="stat">
        <div class="stat-num">10+</div>
        <div class="stat-label">Sample Books</div>
    </div>
    <div class="stat">
        <div class="stat-num">3</div>
        <div class="stat-label">CRUD Operations</div>
    </div>
    <div class="stat">
        <div class="stat-num">100%</div>
        <div class="stat-label">Tested</div>
    </div>
</div>

<section class="features">
    <h2 class="section-title">Manage Your Library</h2>
    <p class="section-subtitle">Everything you need to organise your book collection</p>
    <div class="features-grid">

        <a href="/authors" class="feature-card indigo">
            <div class="feature-icon indigo">👤</div>
            <div class="feature-title">View All Authors</div>
            <div class="feature-desc">Browse the complete list of authors with their nationality, birth year, and email address.</div>
            <span class="feature-link indigo">Browse Authors →</span>
        </a>

        <a href="/authors/new" class="feature-card emerald">
            <div class="feature-icon emerald">✍️</div>
            <div class="feature-title">Add New Author</div>
            <div class="feature-desc">Register a new author with full details including biography, nationality, and contact email.</div>
            <span class="feature-link emerald">Add Author →</span>
        </a>

        <a href="/books" class="feature-card gold">
            <div class="feature-icon gold">📖</div>
            <div class="feature-title">View All Books</div>
            <div class="feature-desc">Explore the library catalogue with titles, genres, publication years, and pricing.</div>
            <span class="feature-link gold">Browse Books →</span>
        </a>

        <a href="/books/new" class="feature-card cyan">
            <div class="feature-icon cyan">➕</div>
            <div class="feature-title">Add New Book</div>
            <div class="feature-desc">Add a book to the library, linking it to an author and including all metadata.</div>
            <span class="feature-link cyan">Add Book →</span>
        </a>

        <a href="/books/join" class="feature-card indigo">
            <div class="feature-icon indigo">🔗</div>
            <div class="feature-title">Book–Author Join View</div>
            <div class="feature-desc">A combined view showing all books alongside their authors using a JPQL inner join query.</div>
            <span class="feature-link indigo">View Join Data →</span>
        </a>

        <a href="/h2-console" target="_blank" class="feature-card emerald">
            <div class="feature-icon emerald">🗄️</div>
            <div class="feature-title">H2 Database Console</div>
            <div class="feature-desc">Inspect the in-memory database directly using the H2 web console. Opens in a new tab.</div>
            <span class="feature-link emerald">Open Console →</span>
        </a>

    </div>
</section>

<footer>
    <p>Library Management System &copy; 2024 &mdash; Built with Spring Boot 3.2, JPA/Hibernate, H2, and JSP</p>
</footer>

</body>
</html>
