# Script PowerShell pour pousser le Workshop 5 vers GitHub
# Usage: .\push-to-github.ps1

Write-Host "=== Workshop 5 - Push vers GitHub ===" -ForegroundColor Cyan
Write-Host ""

# Vérifier si Git est installé
try {
    $gitVersion = git --version
    Write-Host "✓ Git installé: $gitVersion" -ForegroundColor Green
} catch {
    Write-Host "✗ Git n'est pas installé. Veuillez l'installer d'abord." -ForegroundColor Red
    exit 1
}

# Vérifier si on est dans un dépôt Git
if (Test-Path .git) {
    Write-Host "✓ Dépôt Git déjà initialisé" -ForegroundColor Green
} else {
    Write-Host "Initialisation du dépôt Git..." -ForegroundColor Yellow
    git init
    Write-Host "✓ Dépôt Git initialisé" -ForegroundColor Green
}

# Vérifier le statut
Write-Host ""
Write-Host "Statut actuel:" -ForegroundColor Cyan
git status

# Demander confirmation
Write-Host ""
$confirm = Read-Host "Voulez-vous continuer? (O/N)"
if ($confirm -ne "O" -and $confirm -ne "o" -and $confirm -ne "Y" -and $confirm -ne "y") {
    Write-Host "Annulé." -ForegroundColor Yellow
    exit 0
}

# Ajouter tous les fichiers
Write-Host ""
Write-Host "Ajout des fichiers..." -ForegroundColor Yellow
git add .
Write-Host "✓ Fichiers ajoutés" -ForegroundColor Green

# Commit
Write-Host ""
$commitMessage = Read-Host "Message de commit (ou appuyez sur Entrée pour utiliser le message par défaut)"
if ([string]::IsNullOrWhiteSpace($commitMessage)) {
    $commitMessage = "Workshop 5: Spring Boot REST API with MongoDB - Initial commit"
}

Write-Host "Création du commit..." -ForegroundColor Yellow
git commit -m $commitMessage
Write-Host "✓ Commit créé" -ForegroundColor Green

# Vérifier si remote existe
Write-Host ""
$remoteUrl = git remote get-url origin 2>$null
if ($LASTEXITCODE -eq 0) {
    Write-Host "Remote existant: $remoteUrl" -ForegroundColor Cyan
    $changeRemote = Read-Host "Voulez-vous changer le remote? (O/N)"
    if ($changeRemote -eq "O" -or $changeRemote -eq "o") {
        $newUrl = Read-Host "Entrez l'URL du dépôt GitHub (ex: https://github.com/USERNAME/REPO.git)"
        git remote set-url origin $newUrl
        Write-Host "✓ Remote mis à jour" -ForegroundColor Green
    }
} else {
    Write-Host "Aucun remote configuré." -ForegroundColor Yellow
    $addRemote = Read-Host "Voulez-vous ajouter un remote? (O/N)"
    if ($addRemote -eq "O" -or $addRemote -eq "o") {
        $repoUrl = Read-Host "Entrez l'URL du dépôt GitHub (ex: https://github.com/USERNAME/REPO.git)"
        git remote add origin $repoUrl
        Write-Host "✓ Remote ajouté" -ForegroundColor Green
    }
}

# Pousser vers GitHub
Write-Host ""
$push = Read-Host "Voulez-vous pousser vers GitHub maintenant? (O/N)"
if ($push -eq "O" -or $push -eq "o") {
    Write-Host "Poussage vers GitHub..." -ForegroundColor Yellow
    
    # S'assurer qu'on est sur la branche main
    git branch -M main 2>$null
    
    # Pousser
    git push -u origin main
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host ""
        Write-Host "✓ Succès! Le code a été poussé vers GitHub." -ForegroundColor Green
        Write-Host ""
        Write-Host "Prochaines étapes:" -ForegroundColor Cyan
        Write-Host "1. Vérifiez votre dépôt sur GitHub" -ForegroundColor White
        Write-Host "2. Ajoutez une description et des tags si nécessaire" -ForegroundColor White
    } else {
        Write-Host ""
        Write-Host "✗ Erreur lors du push." -ForegroundColor Red
        Write-Host "Vérifiez:" -ForegroundColor Yellow
        Write-Host "- Que le dépôt GitHub existe" -ForegroundColor White
        Write-Host "- Que vous avez les permissions" -ForegroundColor White
        Write-Host "- Que vous utilisez un Personal Access Token si nécessaire" -ForegroundColor White
    }
} else {
    Write-Host ""
    Write-Host "Pour pousser plus tard, exécutez:" -ForegroundColor Cyan
    Write-Host "  git push -u origin main" -ForegroundColor White
}

Write-Host ""
Write-Host "Terminé!" -ForegroundColor Green





