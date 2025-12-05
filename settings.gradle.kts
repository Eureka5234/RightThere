pluginManagement {
    repositories {
        maven { url = uri("https://maven.aliyun.com/repository/public") }
        maven { url = uri("https://maven.aliyun.com/repository/central") }
        maven { url = uri("https://maven.aliyun.com/repository/gradle-plugin") }
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        // 阿里云镜像放在前面
        maven { url = uri("https://maven.aliyun.com/repository/public") }
        maven { url = uri("https://maven.aliyun.com/repository/central") }

        google()
        mavenCentral()

        // 腾讯地图仓库 - 调整顺序
        maven {
            url = uri("https://mirrors.tencent.com/nexus/repository/maven-public/")
        }
        maven {
            url = uri("https://mirrors.tencent.com/repository/maven/tencent_public/")
        }
        maven {
            url = uri("https://mirrors.tencent.com/repository/maven/tencent_public_snapshots/")
        }

        // 其他可能的源
        maven {
            url = uri("https://oss.sonatype.org/content/groups/public")
        }
        maven {
            url = uri("https://oss.sonatype.org/content/repositories/snapshots/")
        }
        maven {
            url = uri("https://oss.sonatype.org/content/repositories/staging/")
        }
    }
}

rootProject.name = "JnuExperiment2025"
include(":app")