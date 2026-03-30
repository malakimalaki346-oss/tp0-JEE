<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Malak Inventory Management System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .container {
            background: white;
            border-radius: 20px;
            box-shadow: 0 20px 60px rgba(0,0,0,0.3);
            padding: 40px;
            max-width: 900px;
            width: 90%;
            text-align: center;
        }

        h1 {
            color: #764ba2;
            margin-bottom: 10px;
            font-size: 2.5em;
        }

        .subtitle {
            color: #666;
            margin-bottom: 30px;
            font-size: 1.1em;
        }

        .author {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 15px;
            border-radius: 10px;
            margin-bottom: 30px;
            font-size: 1.2em;
        }

        .cards {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
            gap: 25px;
            margin: 30px 0;
        }

        .card {
            background: #f8f9fa;
            padding: 30px 20px;
            border-radius: 15px;
            transition: all 0.3s ease;
            cursor: pointer;
            text-decoration: none;
            display: block;
            border: none;
            box-shadow: 0 5px 15px rgba(0,0,0,0.1);
        }

        .card:hover {
            transform: translateY(-8px);
            box-shadow: 0 15px 30px rgba(0,0,0,0.2);
        }

        .card-icon {
            font-size: 56px;
            margin-bottom: 15px;
        }

        .card h3 {
            color: #764ba2;
            margin-bottom: 12px;
            font-size: 1.5em;
        }

        .card p {
            color: #666;
            font-size: 0.95em;
            line-height: 1.5;
        }

        .stats {
            margin-top: 30px;
            padding-top: 20px;
            border-top: 2px solid #f0f0f0;
            display: flex;
            justify-content: space-around;
            flex-wrap: wrap;
            gap: 15px;
        }

        .stat-item {
            text-align: center;
        }

        .stat-number {
            font-size: 1.5em;
            font-weight: bold;
            color: #764ba2;
        }

        .stat-label {
            color: #888;
            font-size: 0.85em;
        }

        @media (max-width: 600px) {
            .container {
                padding: 25px;
            }
            h1 {
                font-size: 1.8em;
            }
            .cards {
                grid-template-columns: 1fr;
            }
        }

        .btn-custom {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            border: none;
            color: white;
            padding: 10px 25px;
            border-radius: 25px;
            margin-top: 15px;
            display: inline-block;
            text-decoration: none;
            transition: all 0.3s;
        }

        .btn-custom:hover {
            transform: scale(1.05);
            color: white;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>🏪 Gestion d'Inventaire</h1>
        <div class="subtitle">Système complet de gestion de stock avec Jakarta EE</div>

        <div class="author">
            ✨ Développé par <strong>Malak Nait Haddou</strong> ✨
        </div>

        <div class="cards">
            <a href="${pageContext.request.contextPath}/clients" class="card">
                <div class="card-icon">👥</div>
                <h3>Gestion des Clients</h3>
                <p>Ajouter, modifier, supprimer et consulter la liste complète des clients de l'application</p>
                <div class="btn-custom">Accéder →</div>
            </a>

            <a href="${pageContext.request.contextPath}/articles" class="card">
                <div class="card-icon">📦</div>
                <h3>Gestion des Articles</h3>
                <p>Gérer l'inventaire, suivre les stocks, rechercher des produits par catégorie</p>
                <div class="btn-custom">Accéder →</div>
            </a>
        </div>

        <div class="stats">
            <div class="stat-item">
                <div class="stat-number">🔧 Jakarta EE 9.1</div>
                <div class="stat-label">Technologie</div>
            </div>
            <div class="stat-item">
                <div class="stat-number">🗄️ Hibernate 6.1</div>
                <div class="stat-label">ORM</div>
            </div>
            <div class="stat-item">
                <div class="stat-number">📊 MVC</div>
                <div class="stat-label">Architecture</div>
            </div>
            <div class="stat-item">
                <div class="stat-number">🎨 DAO Générique</div>
                <div class="stat-label">Pattern</div>
            </div>
        </div>
    </div>
</body>
</html>