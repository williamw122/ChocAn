// author: Davis Lowry
package project4;

import java.util.ArrayList;
import java.util.List;

/**
 * This class manages membership records for members and providers.
 * 
 * @author Davis Lowry
 * @version 1.0
 */
public class MembershipRecords {
    
    private static List<Member> memList = new ArrayList<>();
    private static List<Provider> provList = new ArrayList<>();
    
    private static Manager manager = new Manager("Joe Manager", 1);
    private static Operator operator = new Operator("Joe Operator", 1);
    
    /**
     * Gets the list of members.
     * 
     * @return The list of members.
     */
    public static List<Member> getMemList() {
        return memList;
    }
    
    /**
     * Gets the list of providers.
     * 
     * @return The list of providers.
     */
    public static List<Provider> getProvList() {
        return provList;
    }

    /**
     * Deletes a member based on their ID.
     * 
     * @param delMemID The ID of the member to be deleted.
     */
    public static void deleteMem(int delMemID) {
        Member memToDelete = findMember(delMemID);
        memList.remove(memToDelete);
    }

    /**
     * Deletes a provider based on their ID.
     * 
     * @param delProvID The ID of the provider to be deleted.
     */
    public static void deleteProv(int delProvID) {
        Provider provToDelete = findProvider(delProvID);
        provList.remove(provToDelete);
    }

    /**
     * Adds a member to the list.
     * 
     * @param member The member to be added.
     * @return The added member.
     */
    public static Member addMemList(Member member) {
        if (member != null) {
            memList.add(member);
            return member;
        } else {
            return null;
        }
    }

    /**
     * Adds a provider to the list.
     * 
     * @param provider The provider to be added.
     * @return The added provider.
     */
    public static Provider addProvList(Provider provider) {
        if (provider != null) {
            provList.add(provider);
            return provider;
        } else {
            return provider;
        }
    }

    /**
     * Finds a member based on their ID number.
     * 
     * @param memberNum The ID number of the member to be found.
     * @return The found member or null if not found.
     */
    public static Member findMember(int memberNum) {
        for (Member member : memList) {
            if (member.getMemberCard().getMemberNum() == memberNum) {
                return member;
            }
        }
        return null;
    }

    /**
     * Finds a provider based on their ID number.
     * 
     * @param providerNum The ID number of the provider to be found.
     * @return The found provider or null if not found.
     */
    public static Provider findProvider(int providerNum) {
        for (Provider provider : provList) {
            if (provider.getProviderNum() == providerNum) {
                return provider;
            }
        }
        return null;
    }

    /**
     * Gets the manager object.
     * 
     * @return The manager object.
     */
    public static Manager getManager() {
        return manager;
    }

    /**
     * Gets the operator object.
     * 
     * @return The operator object.
     */
    public static Operator getOperator() {
        return operator;
    }
}
