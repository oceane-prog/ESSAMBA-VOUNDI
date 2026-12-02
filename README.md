# SpamGuard

SpamGuard est une application Android qui analyse un SMS pour estimer s’il s’agit d’un spam.

## Contenu du dépôt

- `android/` : application Android en Java
- `ml/` : données et entraînement du modèle
- `api/` : API FastAPI
- `requirements.txt` : dépendances Python

## Dataset

Le modèle utilise le dataset SMS Spam Collection, qui contient des SMS en anglais étiquetés `ham` (message normal) ou `spam`.

Source : Almeida, T. & Hidalgo, J. (2011). SMS Spam Collection, UCI Machine Learning Repository. https://doi.org/10.24432/C5CC84

## Limite connue

Le dataset est en anglais. Le modèle peut donc mal reconnaître les arnaques rédigées en français.
## Résultats de l'entraînement

Le dataset contient 5 574 SMS. L'entraînement a utilisé 4 459 SMS et l'évaluation 1 115 SMS.

| Modèle | Exactitude | Précision spam | Rappel spam | F1 spam |
|---|---:|---:|---:|---:|
| Naive Bayes | 0.9874 | 0.9927 | 0.9128 | 0.9510 |
| Régression logistique | 0.9749 | 1.0000 | 0.8121 | 0.8963 |

Le modèle retenu est Naive Bayes, car il obtient le meilleur F1-score pour la classe spam.
