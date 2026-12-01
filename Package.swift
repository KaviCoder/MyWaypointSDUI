// swift-tools-version:5.3

import PackageDescription

let package = Package(
    name: "Shared",
    platforms: [
        .iOS(.v13)
    ],
    products: [
        .library(
            name: "Shared",
            targets: ["Shared"]
        )
    ],
    targets: [
        .binaryTarget(
            name: "Shared",
            url: "https://github.com/KaviCoder/MyWaypointSDUI/releases/download/1.0.1/Shared.xcframework.zip",
            checksum: "3d355316f35e102a0e6ed87dcda4d7b20d2d597ac82694caa340b17d007735df"
        )
    ]
)
