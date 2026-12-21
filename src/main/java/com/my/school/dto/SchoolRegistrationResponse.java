package com.my.school.dto;


/*Remember:

The database-generated school ID is our tenant ID.

We don't need to create a separate tenant record.
 */

public record SchoolRegistrationResponse(
        Long tenantId,
        String schoolCode,
        String schoolName,
        String status,
        String message
) {}
