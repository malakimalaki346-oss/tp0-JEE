<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Articles - Malak Inventory</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <style>
        body {
            background: #f4f6f9;
        }
        .navbar-custom {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        }
        .navbar-custom .navbar-brand, .navbar-custom .nav-link {
            color: white;
        }
        .card-header-custom {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
        }
        .btn-primary-custom {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            border: none;
        }
        .btn-primary-custom:hover {
            background: linear-gradient(135deg, #764ba2 0%, #667eea 100%);
        }
        .stock-low {
            color: #dc3545;
            font-weight: bold;
        }
        .stock-medium {
            color: #ffc107;
            font-weight: bold;
        }
        .stock-high {
            color: #28a745;
            font-weight: bold;
        }
        .search-box {
            max-width: 300px;
        }
        footer {
            background: white;
            margin-top: 50px;
            padding: 20px 0;
            text-align: center;
            color: #666;
            border-top: 1px solid #dee2e6;
        }
    </style>
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-custom">
        <div class="container">
            <a class="navbar-brand" href="${pageContext.request.contextPath}/">
                <i class="fas fa-boxes me-2"></i>Malak Inventory System
            </a>
            <div class="collapse navbar-collapse">
                <ul class="navbar-nav ms-auto">
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/">
                            <i class="fas fa-home me-1"></i>Accueil
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/clients">
                            <i class="fas fa-users me-1"></i>Clients
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link active" href="${pageContext.request.contextPath}/articles">
                            <i class="fas fa-box me-1"></i>Articles
                        </a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container mt-4">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <div>
                <h2><i class="fas fa-box me-2 text-primary"></i>Gestion des Articles</h2>
                <p class="text-muted">Gérez votre inventaire de produits</p>
            </div>
            <a href="${pageContext.request.contextPath}/articles/form" class="btn btn-primary-custom">
                <i class="fas fa-plus-circle me-2"></i>Nouvel Article
            </a>
        </div>

        <!-- Search Bar -->
        <div class="row mb-4">
            <div class="col-md-6">
                <form action="${pageContext.request.contextPath}/articles" method="get" class="d-flex">
                    <input type="text" class="form-control me-2" name="keyword"
                           placeholder="Rechercher par nom ou description..." value="${keyword}">
                    <button type="submit" class="btn btn-primary-custom">
                        <i class="fas fa-search me-1"></i>Rechercher
                    </button>
                </form>
            </div>
            <div class="col-md-6 text-end">
                <c:if test="${lowStockCount != null && lowStockCount > 0}">
                    <div class="alert alert-warning mb-0">
                        <i class="fas fa-exclamation-triangle me-2"></i>
                        Attention: ${lowStockCount} article(s) en stock faible (≤ 10)
                    </div>
                </c:if>
            </div>
        </div>

        <!-- Articles Table -->
        <div class="card shadow-sm">
            <div class="card-header card-header-custom">
                <i class="fas fa-list me-2"></i>Liste des Articles
                <span class="badge bg-light text-dark ms-2">${totalArticles != null ? totalArticles : articles.size()} article(s)</span>
            </div>
            <div class="card-body p-0">
                <div class="table-responsive">
                    <table class="table table-hover mb-0">
                        <thead class="table-light">
                            <tr>
                                <th>ID</th>
                                <th>Désignation</th>
                                <th>Référence</th>
                                <th>Catégorie</th>
                                <th>Prix Unitaire</th>
                                <th>Quantité Stock</th>
                                <th>Valeur Stock</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="article" items="${articles}">
                                <tr>
                                    <td>${article.id}</td>
                                    <td><strong>${article.designation}</strong><br>
                                        <small class="text-muted">${article.description}</small>
                                    </td>
                                    <td><code>${article.reference}</code></td>
                                    <td><span class="badge bg-info">${article.categorie}</span></td>
                                    <td class="fw-bold">${article.prixUnitaire} €</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${article.quantiteStock <= 10}">
                                                <span class="stock-low">
                                                    <i class="fas fa-exclamation-circle"></i> ${article.quantiteStock}
                                                </span>
                                            </c:when>
                                            <c:when test="${article.quantiteStock <= 30}">
                                                <span class="stock-medium">
                                                    <i class="fas fa-chart-line"></i> ${article.quantiteStock}
                                                </span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="stock-high">
                                                    <i class="fas fa-check-circle"></i> ${article.quantiteStock}
                                                </span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td class="fw-bold text-primary">${article.valeurStock} €</td>
                                    <td>
                                        <a href="${pageContext.request.contextPath}/articles/form?id=${article.id}"
                                           class="btn btn-sm btn-outline-primary me-2">
                                            <i class="fas fa-edit"></i>
                                        </a>
                                        <a href="${pageContext.request.contextPath}/articles/delete?id=${article.id}"
                                           class="btn btn-sm btn-outline-danger"
                                           onclick="return confirm('Supprimer cet article ?')">
                                            <i class="fas fa-trash"></i>
                                        </a>
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty articles}">
                                <tr>
                                    <td colspan="8" class="text-center py-5">
                                        <i class="fas fa-box-open fa-3x text-muted mb-3 d-block"></i>
                                        <p class="text-muted">Aucun article trouvé</p>
                                        <a href="${pageContext.request.contextPath}/articles/form" class="btn btn-primary-custom">
                                            <i class="fas fa-plus me-1"></i>Ajouter un article
                                        </a>
                                    </td>
                                </tr>
                            </c:if>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>

    <footer>
        <div class="container">
            <p class="mb-0">© 2024 - Développé par <strong>Malak Nait Haddou</strong></p>
        </div>
    </footer>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>