#!/bin/bash

# ============================================================================
# GovPlatform Documentation Portal Setup Script
# ============================================================================
# This script sets up and runs the MkDocs Material documentation portal
# for the Government Enterprise Multi-Tenant Platform project.
#
# License: MIT
# ============================================================================

set -e

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Project root directory
PROJECT_ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"

echo -e "${BLUE}============================================${NC}"
echo -e "${BLUE}  GovPlatform Documentation Portal Setup${NC}"
echo -e "${BLUE}============================================${NC}"
echo ""

# Check if Python is installed
check_python() {
    echo -e "${YELLOW}Checking Python installation...${NC}"
    if command -v python3 &> /dev/null; then
        PYTHON_CMD="python3"
        echo -e "${GREEN}✓ Python 3 found: $(python3 --version)${NC}"
    elif command -v python &> /dev/null; then
        PYTHON_CMD="python"
        echo -e "${GREEN}✓ Python found: $(python --version)${NC}"
    else
        echo -e "${RED}✗ Python not found. Please install Python 3.8+${NC}"
        exit 1
    fi
}

# Check if pip is installed
check_pip() {
    echo -e "${YELLOW}Checking pip installation...${NC}"
    if command -v pip3 &> /dev/null; then
        PIP_CMD="pip3"
        echo -e "${GREEN}✓ pip3 found${NC}"
    elif command -v pip &> /dev/null; then
        PIP_CMD="pip"
        echo -e "${GREEN}✓ pip found${NC}"
    else
        echo -e "${RED}✗ pip not found. Please install pip${NC}"
        exit 1
    fi
}

# Install MkDocs and dependencies
install_dependencies() {
    echo ""
    echo -e "${YELLOW}Installing MkDocs Material and dependencies...${NC}"

    $PIP_CMD install --upgrade pip
    $PIP_CMD install mkdocs-material
    $PIP_CMD install mkdocs-material-extensions
    $PIP_CMD install pymdown-extensions

    echo -e "${GREEN}✓ Dependencies installed${NC}"
}

# Create symlinks for docs
setup_docs() {
    echo ""
    echo -e "${YELLOW}Setting up documentation structure...${NC}"

    DOCS_DIR="$PROJECT_ROOT/docs"

    # Create docs directory if it doesn't exist
    mkdir -p "$DOCS_DIR"

    # Create symlinks for requirement documents
    mkdir -p "$DOCS_DIR/01-requirements/business-requirements"
    mkdir -p "$DOCS_DIR/01-requirements/functional-requirements"
    mkdir -p "$DOCS_DIR/01-requirements/non-functional-requirements"
    mkdir -p "$DOCS_DIR/01-requirements/stakeholders"
    mkdir -p "$DOCS_DIR/01-requirements/use-cases"
    mkdir -p "$DOCS_DIR/01-requirements/traceability"

    # Create symlinks for design documents
    mkdir -p "$DOCS_DIR/02-design/architecture"
    mkdir -p "$DOCS_DIR/02-design/high-level-design"
    mkdir -p "$DOCS_DIR/02-design/low-level-design"
    mkdir -p "$DOCS_DIR/02-design/database"
    mkdir -p "$DOCS_DIR/02-design/api"
    mkdir -p "$DOCS_DIR/02-design/ui-ux"
    mkdir -p "$DOCS_DIR/02-design/security"

    # Create symlinks for build documents
    mkdir -p "$DOCS_DIR/03-build/infrastructure"
    mkdir -p "$DOCS_DIR/03-build/backend"
    mkdir -p "$DOCS_DIR/03-build/frontend"
    mkdir -p "$DOCS_DIR/03-build/database"
    mkdir -p "$DOCS_DIR/03-build/pipelines"

    # Create symlinks for test documents
    mkdir -p "$DOCS_DIR/04-test/strategy"
    mkdir -p "$DOCS_DIR/04-test/test-plans"
    mkdir -p "$DOCS_DIR/04-test/test-cases"
    mkdir -p "$DOCS_DIR/04-test/automation"
    mkdir -p "$DOCS_DIR/04-test/reports"

    # Create artifacts directory
    mkdir -p "$DOCS_DIR/artifacts"

    # Copy or symlink actual documents
    # Requirements
    cp -f "$PROJECT_ROOT/01-requirements/business-requirements/"*.md "$DOCS_DIR/01-requirements/business-requirements/" 2>/dev/null || true
    cp -f "$PROJECT_ROOT/01-requirements/functional-requirements/"*.md "$DOCS_DIR/01-requirements/functional-requirements/" 2>/dev/null || true
    cp -f "$PROJECT_ROOT/01-requirements/non-functional-requirements/"*.md "$DOCS_DIR/01-requirements/non-functional-requirements/" 2>/dev/null || true
    cp -f "$PROJECT_ROOT/01-requirements/stakeholders/"*.md "$DOCS_DIR/01-requirements/stakeholders/" 2>/dev/null || true
    cp -f "$PROJECT_ROOT/01-requirements/use-cases/"*.md "$DOCS_DIR/01-requirements/use-cases/" 2>/dev/null || true
    cp -f "$PROJECT_ROOT/01-requirements/traceability/"*.md "$DOCS_DIR/01-requirements/traceability/" 2>/dev/null || true
    cp -f "$PROJECT_ROOT/01-requirements/GLOSSARY.md" "$DOCS_DIR/01-requirements/" 2>/dev/null || true

    # Design
    cp -f "$PROJECT_ROOT/02-design/architecture/"*.md "$DOCS_DIR/02-design/architecture/" 2>/dev/null || true

    # Reference documents
    cp -f "$PROJECT_ROOT/DECISIONS_LOG.md" "$DOCS_DIR/" 2>/dev/null || true
    cp -f "$PROJECT_ROOT/AGENT_MANIFEST.md" "$DOCS_DIR/" 2>/dev/null || true
    cp -f "$PROJECT_ROOT/PROJECT_STATUS.md" "$DOCS_DIR/" 2>/dev/null || true
    cp -f "$PROJECT_ROOT/artifacts/"*.md "$DOCS_DIR/artifacts/" 2>/dev/null || true

    echo -e "${GREEN}✓ Documentation structure ready${NC}"
}

# Create placeholder index files for empty directories
create_placeholders() {
    echo ""
    echo -e "${YELLOW}Creating placeholder pages...${NC}"

    # Design placeholders
    for dir in high-level-design low-level-design database api ui-ux security; do
        if [ ! -f "$PROJECT_ROOT/docs/02-design/$dir/index.md" ]; then
            echo "# ${dir^}" > "$PROJECT_ROOT/docs/02-design/$dir/index.md"
            echo "" >> "$PROJECT_ROOT/docs/02-design/$dir/index.md"
            echo "**Status:** Pending ⏳" >> "$PROJECT_ROOT/docs/02-design/$dir/index.md"
            echo "" >> "$PROJECT_ROOT/docs/02-design/$dir/index.md"
            echo "This section is under development." >> "$PROJECT_ROOT/docs/02-design/$dir/index.md"
        fi
    done

    # Build placeholders
    for dir in infrastructure backend frontend database pipelines; do
        if [ ! -f "$PROJECT_ROOT/docs/03-build/$dir/index.md" ]; then
            echo "# ${dir^}" > "$PROJECT_ROOT/docs/03-build/$dir/index.md"
            echo "" >> "$PROJECT_ROOT/docs/03-build/$dir/index.md"
            echo "**Status:** Pending ⏳" >> "$PROJECT_ROOT/docs/03-build/$dir/index.md"
            echo "" >> "$PROJECT_ROOT/docs/03-build/$dir/index.md"
            echo "This section is under development." >> "$PROJECT_ROOT/docs/03-build/$dir/index.md"
        fi
    done

    # Test placeholders
    for dir in strategy test-plans test-cases automation reports; do
        if [ ! -f "$PROJECT_ROOT/docs/04-test/$dir/index.md" ]; then
            echo "# ${dir^}" > "$PROJECT_ROOT/docs/04-test/$dir/index.md"
            echo "" >> "$PROJECT_ROOT/docs/04-test/$dir/index.md"
            echo "**Status:** Pending ⏳" >> "$PROJECT_ROOT/docs/04-test/$dir/index.md"
            echo "" >> "$PROJECT_ROOT/docs/04-test/$dir/index.md"
            echo "This section is under development." >> "$PROJECT_ROOT/docs/04-test/$dir/index.md"
        fi
    done

    echo -e "${GREEN}✓ Placeholder pages created${NC}"
}

# Build the documentation
build_docs() {
    echo ""
    echo -e "${YELLOW}Building documentation...${NC}"

    cd "$PROJECT_ROOT"
    mkdocs build

    echo -e "${GREEN}✓ Documentation built successfully${NC}"
    echo -e "${GREEN}  Output: $PROJECT_ROOT/site/${NC}"
}

# Serve the documentation
serve_docs() {
    echo ""
    echo -e "${GREEN}============================================${NC}"
    echo -e "${GREEN}  Starting Documentation Portal${NC}"
    echo -e "${GREEN}============================================${NC}"
    echo ""
    echo -e "${BLUE}Portal URL: http://localhost:8000${NC}"
    echo -e "${YELLOW}Press Ctrl+C to stop the server${NC}"
    echo ""

    cd "$PROJECT_ROOT"
    mkdocs serve --dev-addr=0.0.0.0:8000
}

# Main execution
main() {
    case "${1:-serve}" in
        install)
            check_python
            check_pip
            install_dependencies
            setup_docs
            create_placeholders
            echo ""
            echo -e "${GREEN}✓ Installation complete!${NC}"
            echo -e "${BLUE}Run './scripts/setup-portal.sh serve' to start the portal${NC}"
            ;;
        build)
            setup_docs
            create_placeholders
            build_docs
            ;;
        serve)
            setup_docs
            create_placeholders
            serve_docs
            ;;
        *)
            echo "Usage: $0 {install|build|serve}"
            echo ""
            echo "Commands:"
            echo "  install  - Install dependencies and setup"
            echo "  build    - Build static documentation site"
            echo "  serve    - Start development server (default)"
            exit 1
            ;;
    esac
}

main "$@"
