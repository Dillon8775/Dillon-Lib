# Version 1.3.1 | Minecraft 26.4

## Changes
- Remove `YaclOneConfigBridge`. After further testing with OneClient, it does not pair best with Quality of Queso's config.
- Renamed `dillonlibconfig` command to `dillonlib_configs_client` command, which can reload any client command and requires no permission.
- Added a new dillon, `dillonlib_configs_common`, which can reload any common/server config, as long as the user has admin permissions.