<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Formulaire Client - Malak Inventory</title>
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
            overflow: hidden;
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
        .form-label {
            font-weight: 600;
            color: #555;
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
                <i class="fas fa-user-circle fa-3x mb-2"></i>
                <h3 class="mb-0">${client != null ? 'Modifier le Client' : 'Ajouter un Nouveau Client'}</h3>
                <p class="mb-0 mt-2">Saisissez les informations du client</p>
            </div>
            <div class="card-body p-4">
                <c:if test="${client != null}">
                    <form action="${pageContext.request.contextPath}/clients/save" method="post">
                    <input type="hidden" name="id" value="${client.id}">
                </c:if>
                <c:if test="${client == null}">
                    <form action="${pageContext.request.contextPath}/clients/save" method="post">
                </c:if>

                    <div class="row">
                        <div class="col-md-6 mb-3">
                            <label class="form-label required">Prénom</label>
                            <input type="text" class="form-control" name="prenom"
                                   value="${client.prenom}" required>
                        </div>
                        <div class="col-md-6 mb-3">
                            <label class="form-label required">Nom de famille</label>
                            <input type="text" class="form-control" name="nomFamille"
                                   value="${client.nomFamille}" required>
                        </div>
                    </div>

                    <div class="mb-3">
                        <label class="form-label required">Adresse email</label>
                        <input type="email" class="form-control" name="courriel"
                               value="${client.courriel}" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label ${client == null ? 'required' : ''}">Mot de passe</label>
                        <input type="password" class="form-control" name="motDePasse"
                               ${client == null ? 'required' : ''}>
                        <c:if test="${client != null}">
                            <small class="text-muted">Laissez vide pour conserver le mot de passe actuel</small>
                        </c:if>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Téléphone</label>
                        <input type="tel" class="form-control" name="telephone"
                               value="${client.telephone}">
                    </div>

                    <div class="d-flex gap-2">
                        <button type="submit" class="btn btn-submit text-white flex-grow-1">
                            <i class="fas fa-save me-2"></i>Enregistrer
                        </button>
                        <a href="${pageContext.request.contextPath}/clients" class="btn btn-secondary">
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