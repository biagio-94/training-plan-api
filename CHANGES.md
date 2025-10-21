# Changes

- **Refactored the entire project to align with the `openapi.yml` specification.** This included a major overhaul of DTOs, entities, mappers, services, and controllers.
- **Resolved numerous compilation errors** that arose from inconsistencies between the `openapi.yml` and the existing domain model.
- **Fixed failing tests** by addressing security configurations (CSRF) and incorrect API endpoint paths.
- **Deleted obsolete code**, including unused controllers, services, and tests, to clean up the codebase.
- **Added new endpoints and schemas to `openapi.yml`** for workout and mesocycle management, as per the original request.
