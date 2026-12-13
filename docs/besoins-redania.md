# Redania se branche en janvier

Pour chaque besoin, **avant de coder**, écrivez la requête : verbe, URL, corps, codes de retour.
On tranche ensemble, puis vous codez.

1. « Je veux les quêtes pour les mages. Et seulement celles qui sont à faire. »
2. « Je veux les quêtes de ce chasseur. »
3. « Je veux publier une quête. »
4. « La récompense en or est fausse, je la corrige. »
5. « Je confie une quête à un chasseur. » Et s'il est déjà pris ?

## La règle de la maison

- Le **service** lève une exception métier.
- Le **contrôleur** ne traite que le succès et renvoie un objet métier.
- Le **`ControllerAdvice`** traduit l'exception en code HTTP, au format `ProblemDetail`.
- Le client n'envoie que ce qu'il a le droit de décider.
