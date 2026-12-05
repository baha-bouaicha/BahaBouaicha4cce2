Question 1 : Le VehiculeResponseDTO contient l’id et le statut parce qu’ils sont générés automatiquement, tandis que le VehiculeRequestDTO contient seulement les informations saisies par l’utilisateur.

Question 2 : La conversion toDto doit être dans le service avec @Transactional pour accéder correctement aux données liées au véhicule avant la fermeture de la transaction.

Question 3 : On place les contraintes de validation dans le DTO pour vérifier les données saisies par l’utilisateur avant de les enregistrer dans la base de données.
