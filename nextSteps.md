# Security Next Steps

## Secrets
* Realistically an application.properties file should be created for secrets like usernames and passwords so they are not given in plain text
 (This wouldn't be pushed due to the .gitignore so I opted to hardcode username and password for this challenge)

## Data Persistence
* Adding in a database such as Postgres will allow for data to persist across sessions
* This will also allow for better predefined roles to be created for authorization purposes

## Request Validation
* Springboot has features to set features to @NonNull, this can be used to validate requests and allows us to toss requests that don't meet the parameters 

## Addition of Rate Limiting
* We could use a cache like Redis with a set TTL, so attackers can only guess so many passwords before their request limit runs out

## TLS
* Transport layer security will need to be added for passwords, as of right now as they are in transit they are in plain text and will
will be interceptable in a readable format

