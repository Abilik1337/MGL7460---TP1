package ca.uqam.mgl7460_263.types.utils;

import ca.uqam.mgl7460_263.types.clients.AbonneMQTT;

/**
 * Record Abonnement. Chaque Abonnement est un triplet consistent en l'<code>abonne</code>,
 * de type <code>AbonneMQTT</code>, le <code>typeAnnonce</code>, du type
 * @param abonne
 * @param typeAnnonce
 * @param filtreAnnonce
 * @param traitementAnnonce
 */
public record Abonnement (AbonneMQTT abonne, TypeAnnonce typeAnnonce, FiltreAnnonce filtreAnnonce, TraitementAnnonce traitementAnnonce) {
}
