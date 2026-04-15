package tn.esprit.spring.msuser4twin6.portal;

/**
 * Enveloppe des vues portail : même payload que les MS existants, avec métadonnées pour le front / Keycloak futur.
 */
public class PortalViewResponse<T> {

    private String roleScope;
    private Long contextEntityId;
    private String aggregation;
    private String hint;
    private T data;

    public PortalViewResponse() {
    }

    public PortalViewResponse(String roleScope, Long contextEntityId, String aggregation, String hint, T data) {
        this.roleScope = roleScope;
        this.contextEntityId = contextEntityId;
        this.aggregation = aggregation;
        this.hint = hint;
        this.data = data;
    }

    public String getRoleScope() {
        return roleScope;
    }

    public void setRoleScope(String roleScope) {
        this.roleScope = roleScope;
    }

    public Long getContextEntityId() {
        return contextEntityId;
    }

    public void setContextEntityId(Long contextEntityId) {
        this.contextEntityId = contextEntityId;
    }

    public String getAggregation() {
        return aggregation;
    }

    public void setAggregation(String aggregation) {
        this.aggregation = aggregation;
    }

    public String getHint() {
        return hint;
    }

    public void setHint(String hint) {
        this.hint = hint;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
