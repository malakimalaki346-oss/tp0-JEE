<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Formulaire Article - Malak Inventory</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <style>
        body {
            background: #f4f6f9;
        }
        .navbar-custom {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        }
        .form-container {
            max-width: 800px;
            margin: 50px auto;
        }
        .card-form {
            border: none;
            border-radius: 15px;
            box-shadow: 0 5px 20px rgba(0,0,0,0.1);
        }
        .card-header-custom {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 20px;
            text-align: center;
        }
        .btn-submit {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            border: none;
            padding: 12px;
            font-weight: bold;
        }
        .btn-submit:hover {
            background: linear-gradient(135deg, #764ba2 0%, #667eea 100%);
        }
        .required:after {
            content: " *";
            color: red;
        }
    </style>
</head>
<body>
    <nav class="navbar navbar-custom">
        <div class="container">
            <a class="navbar-brand text-white" href="${pageContext.request.contextPath}/">
                <i class="fas fa-boxes me-2"></i>Malak Inventory System
            </a>
        </div>
    </nav>

    <div class="container form-container">
        <div class="card card-form">
            <div class="card-header-custom">
                <i class="fas fa-box fa-3x mb-2"></i>
                <h3 class="mb-0">${article != null ? 'Modifier l\'Article' : 'Ajouter un Nouvel Article'}</h3>
            </div>
            <div class="card-body p-4">
                <c:if test="${article != null}">
                    <form action="${pageContext.request.contextPath}/articles/save" method="post">
                    <input type="hidden" name="id" value="${article.id}">
                </c:if>
                <c:if test="${article == null}">
                    <form action="${pageContext.request.contextPath}/articles/save" method="post">
                </c:if>

                    <div class="mb-3">
                        <label class="form-label required">Désignation</label>
                        <input type="text" class="form-control" name="designation"
                               value="${article.designation}" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Description</label>
                        <textarea class="form-control" name="description" rows="3">${article.description}</textarea>
                    </div>

                    <div class="row">
                        <div class="col-md-6 mb-3">
                            <label class="form-label required">Référence (SKU)</label>
                            <input type="text" class="form-control" name="reference"
                                   value="${article.reference}" required>
                        </div>
                        <div class="col-md-6 mb-3">
                            <label class="form-label required">Catégorie</label>
                            <select class="form-control" name="categorie" required>
                                <option value="">Sélectionnez...</option>
                                <option value="Électronique" ${article.categorie == 'Électronique' ? 'selected' : ''}>Électronique</option>
                                <option value="Vêtements" ${article.categorie == 'Vêtements' ? 'selected' : ''}>Vêtements</option>
                                <option value="Alimentation" ${article.categorie == 'Alimentation' ? 'selected' : ''}>Alimentation</option>
                                <option value="Maison" ${article.categorie == 'Maison' ? 'selected' : ''}>Maison</option>
                                <option value="Autre" ${article.categorie == 'Autre' ? 'selected' : ''}>Autre</option>
                            </select>
                        </div>
                    </div>

                    <div class="row">
                        <div class="col-md-6 mb-3">
                            <label class="form-label required">Prix unitaire (€)</label>
                            <input type="number" step="0.01" class="form-control" name="prixUnitaire"
                                   value="${article.prixUnitaire}" required>
                        </div>
                        <div class="col-md-6 mb-3">
                            <label class="form-label required">Quantité en stock</label>
                            <input type="number" class="form-control" name="quantiteStock"
                                   value="${article.quantiteStock}" required>
                        </div>
                    </div>

                    <div class="d-flex gap-2">
                        <button type="submit" class="btn btn-submit text-white flex-grow-1">
                            <i class="fas fa-save me-2"></i>Enregistrer
                        </button>
                        <a href="${pageContext.request.contextPath}/articles" class="btn btn-secondary">
                            <i class="fas fa-times me-2"></i>Annuler
                        </a>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>