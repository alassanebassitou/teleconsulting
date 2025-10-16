package com.kymia.teleconsulting.domain.enums;

import lombok.Getter;

import java.util.EnumSet;
import java.util.Set;

import static com.kymia.teleconsulting.domain.enums.UserType.*;

@Getter
public enum Feature {
        /* Admin */
        CREATE_ADMIN(ADMIN),
        READ_ALL_ADMINS(ADMIN),
        READ_ADMIN(ADMIN),
        DELETE_ADMIN(ADMIN),
        ACTIVATE_ADMIN(ADMIN),
        DEACTIVATE_ADMIN(ADMIN),

        /* Patient */
        READ_ALL_PATIENTS(ADMIN),
        READ_PATIENT(ADMIN, PATIENT),
        DEACTIVATE_PATIENT(ADMIN),
        ACTIVATE_PATIENT(ADMIN),
        UPDATE_PATIENT(ADMIN, PATIENT),
        DELETE_PATIENT(ADMIN),

        /* User */
        UPDATE_PASSWORD(ADMIN, PATIENT, AGENT),
        UPDATE_PHOTO(ADMIN, PATIENT, AGENT),

        /* Doctor */
        READ_ALL_DOCTORS(ADMIN, PATIENT, AGENT),
        READ_DOCTOR(ADMIN, PATIENT, AGENT),
        DELETE_DOCTOR(ADMIN),
        UPDATE_DOCTOR(ADMIN, AGENT),
        ACTIVATE_DOCTOR(ADMIN),
        DEACTIVATE_DOCTOR(ADMIN),

        /* Media */
        READ_ALL_MEDIAS(ADMIN),
        READ_MEDIA(ADMIN),
        CREATE_MEDIA(ADMIN, PATIENT, AGENT),

        /* Transaction */
        CREATE_TRANSACTION(ADMIN, PATIENT),
        READ_ALL_TRANSACTION(ADMIN, PATIENT),
        READ_TRANSACTION(ADMIN, PATIENT),
        DELETE_TRANSACTION(ADMIN),

        /* Calendar */
        CREATE_CALENDAR(ADMIN, AGENT),
        UPDATE_CALENDAR(ADMIN, AGENT),
        READ_ALL_CALENDARS(ADMIN, AGENT, PATIENT),
        READ_CALENDAR(ADMIN, AGENT, PATIENT),
        DELETE_CALENDAR(ADMIN, AGENT),
        BOOK_CALENDAR(ADMIN, PATIENT),
        UNBOOK_CALENDAR(ADMIN, PATIENT),

        /* Domain */
        CREATE_DOMAIN(ADMIN),
        DELETE_DOMAIN(ADMIN),
        UPDATE_DOMAIN_ICON(ADMIN),
        UPDATE_DOMAIN_NAME(ADMIN),

        /* Location */
        CREATE_COUNTRY(ADMIN),
        UPDATE_COUNTRY(ADMIN),
        DELETE_COUNTRY(ADMIN),
        CREATE_CITY(ADMIN),
        DELETE_CITY(ADMIN),
        UPDATE_CITY(ADMIN),

        /* Discussion */
        CREATE_DISCUSSION_PATIENT(ADMIN, PATIENT),
        CREATE_DISCUSSION_DOCTOR(ADMIN, AGENT),
        UPDATE_DISCUSSION(ADMIN, PATIENT, AGENT),
        DELETE_DISCUSSION(ADMIN),
        READ_DISCUSSION(ADMIN, PATIENT, AGENT),

        /* Consultation */
        CREATE_CONSULTATION(ADMIN, PATIENT),
        UPDATE_CONSULTATION(ADMIN, PATIENT),
        READ_ALL_CONSULTATIONS(ADMIN, AGENT, PATIENT),
        READ_CONSULTATION(ADMIN, AGENT, PATIENT),
        DELETE_CONSULTATION(ADMIN),
        CONFIRM_CONSULTATION(ADMIN, AGENT),
        ANNULE_CONSULTATION(ADMIN, AGENT, PATIENT),
        PAY_CONSULTATION(ADMIN, PATIENT),
        REVIEW_CONSULTATION(ADMIN, PATIENT),
        ARCHIVE_CONSULTATION(ADMIN, PATIENT),
        TERMINATE_CONSULTATION(ADMIN, AGENT);

        private final Set<UserType> roles;

        Feature(UserType... roles){
            this.roles = Set.copyOf(EnumSet.of(ADMIN, roles));
        }
    }
