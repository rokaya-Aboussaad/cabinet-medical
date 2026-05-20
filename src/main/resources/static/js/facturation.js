/**
 * Script de la page facturation (caisse).
 * Gère le panier, les calculs automatiques et l'envoi à Spring Boot.
 */

// Panier en mémoire (tableaux JavaScript)
let panierServices = [];
let panierMedicaments = [];
let factureIdEnregistree = null; // rempli après enregistrement pour le PDF

// --- Au chargement de la page ---
document.addEventListener('DOMContentLoaded', function () {
    const selectCategorie = document.getElementById('selectCategorie');
    const selectMedecin = document.getElementById('selectMedecin');
    const selectMedicament = document.getElementById('selectMedicament');

    // Quand on change de catégorie → charger les médecins via l'API
    selectCategorie.addEventListener('change', async function () {
        const categorieId = this.value;
        selectMedecin.innerHTML = '<option value="">-- Choisir --</option>';
        document.getElementById('prixService').value = '';
        if (!categorieId) {
            selectMedecin.disabled = true;
            return;
        }
        selectMedecin.disabled = false;
        const response = await fetch('/api/medecins?categorieId=' + categorieId);
        const medecins = await response.json();
        medecins.forEach(function (m) {
            const opt = document.createElement('option');
            opt.value = m.id;
            opt.textContent = m.nom;
            opt.dataset.prix = m.prix;
            opt.dataset.nomCategorie = m.nomCategorie;
            opt.dataset.categorieId = m.categorieId;
            selectMedecin.appendChild(opt);
        });
    });

    // Quand on choisit un médecin → afficher le prix
    selectMedecin.addEventListener('change', function () {
        const opt = this.selectedOptions[0];
        document.getElementById('prixService').value = opt && opt.dataset.prix ? opt.dataset.prix : '';
    });

    // Quand on choisit un médicament → afficher le prix
    selectMedicament.addEventListener('change', function () {
        const opt = this.selectedOptions[0];
        document.getElementById('prixMedicament').value = opt && opt.dataset.prix ? opt.dataset.prix : '';
    });

    document.getElementById('btnAjouterService').addEventListener('click', ajouterLigneService);
    document.getElementById('btnAjouterMedicament').addEventListener('click', ajouterLigneMedicament);
    document.getElementById('btnEnregistrer').addEventListener('click', enregistrerFacture);
    document.getElementById('btnPdf').addEventListener('click', imprimerPdf);
});

/** Ajoute une ligne de service au panier */
function ajouterLigneService() {
    const selectMedecin = document.getElementById('selectMedecin');
    const opt = selectMedecin.selectedOptions[0];
    const qte = parseInt(document.getElementById('qteService').value, 10);

    if (!opt || !opt.value) {
        alert('Veuillez choisir un médecin.');
        return;
    }
    if (!qte || qte < 1) {
        alert('Quantité invalide.');
        return;
    }

    const prix = parseFloat(opt.dataset.prix);
    const montant = prix * qte;

    panierServices.push({
        categorieId: parseInt(opt.dataset.categorieId, 10),
        medecinId: parseInt(opt.value, 10),
        nomCategorie: opt.dataset.nomCategorie,
        nomMedecin: opt.textContent,
        prix: prix,
        quantite: qte,
        montant: montant
    });

    afficherTableServices();
    recalculerTotaux();
}

/** Ajoute une ligne de médicament au panier */
function ajouterLigneMedicament() {
    const select = document.getElementById('selectMedicament');
    const opt = select.selectedOptions[0];
    const qte = parseInt(document.getElementById('qteMedicament').value, 10);

    if (!opt || !opt.value) {
        alert('Veuillez choisir un médicament.');
        return;
    }
    if (!qte || qte < 1) {
        alert('Quantité invalide.');
        return;
    }

    const prix = parseFloat(opt.dataset.prix);
    const montant = prix * qte;

    panierMedicaments.push({
        medicamentId: parseInt(opt.value, 10),
        nomMedicament: opt.textContent.split(' - ')[0],
        prix: prix,
        quantite: qte,
        montant: montant
    });

    afficherTableMedicaments();
    recalculerTotaux();
}

/** Affiche le tableau des services */
function afficherTableServices() {
    const tbody = document.querySelector('#tableServices tbody');
    tbody.innerHTML = '';
    panierServices.forEach(function (ligne, index) {
        const tr = document.createElement('tr');
        tr.innerHTML =
            '<td>' + ligne.nomCategorie + '</td>' +
            '<td>' + ligne.nomMedecin + '</td>' +
            '<td>' + ligne.prix + ' DH</td>' +
            '<td>' + ligne.quantite + '</td>' +
            '<td>' + ligne.montant + ' DH</td>' +
            '<td><button type="button" class="btn btn-danger btn-sm" data-index="' + index + '">X</button></td>';
        tr.querySelector('button').addEventListener('click', function () {
            panierServices.splice(index, 1);
            afficherTableServices();
            recalculerTotaux();
        });
        tbody.appendChild(tr);
    });
}

/** Affiche le tableau des médicaments */
function afficherTableMedicaments() {
    const tbody = document.querySelector('#tableMedicaments tbody');
    tbody.innerHTML = '';
    panierMedicaments.forEach(function (ligne, index) {
        const tr = document.createElement('tr');
        tr.innerHTML =
            '<td>' + ligne.nomMedicament + '</td>' +
            '<td>' + ligne.prix + ' DH</td>' +
            '<td>' + ligne.quantite + '</td>' +
            '<td>' + ligne.montant + ' DH</td>' +
            '<td><button type="button" class="btn btn-danger btn-sm" data-index="' + index + '">X</button></td>';
        tr.querySelector('button').addEventListener('click', function () {
            panierMedicaments.splice(index, 1);
            afficherTableMedicaments();
            recalculerTotaux();
        });
        tbody.appendChild(tr);
    });
}

/** Met à jour les totaux en bas de page */
function recalculerTotaux() {
    const totalServices = panierServices.reduce(function (s, l) { return s + l.montant; }, 0);
    const totalMedicaments = panierMedicaments.reduce(function (s, l) { return s + l.montant; }, 0);
    const total = totalServices + totalMedicaments;

    document.getElementById('totalServices').textContent = totalServices;
    document.getElementById('totalMedicaments').textContent = totalMedicaments;
    document.getElementById('totalGeneral').textContent = total;
}

/** Envoie la facture au serveur (JSON) */
async function enregistrerFacture() {
    if (panierServices.length === 0 && panierMedicaments.length === 0) {
        alert('Le panier est vide. Ajoutez au moins une ligne.');
        return;
    }

    const body = {
        code: document.getElementById('codeFacture').value,
        date: document.getElementById('dateFacture').value,
        lignesServices: panierServices,
        lignesMedicaments: panierMedicaments
    };

    const response = await fetch('/facturation/enregistrer', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(body)
    });

    if (!response.ok) {
        alert('Erreur lors de l\'enregistrement.');
        return;
    }

    const data = await response.json();
    factureIdEnregistree = data.factureId;
    document.getElementById('btnPdf').disabled = false;
    document.getElementById('messageFacture').textContent =
        'Facture ' + data.code + ' enregistrée. Total : ' + data.total + ' DH. Vous pouvez imprimer le PDF.';
}

/** Ouvre le PDF dans un nouvel onglet */
function imprimerPdf() {
    if (!factureIdEnregistree) {
        alert('Enregistrez d\'abord la facture.');
        return;
    }
    window.open('/facturation/pdf/' + factureIdEnregistree, '_blank');
}
