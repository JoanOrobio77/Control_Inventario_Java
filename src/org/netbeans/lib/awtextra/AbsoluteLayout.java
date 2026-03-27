package org.netbeans.lib.awtextra;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.LayoutManager2;
import java.awt.Rectangle;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class AbsoluteLayout implements LayoutManager2, Serializable {

    private static final long serialVersionUID = 1L;

    private final Map<Component, AbsoluteConstraints> constraints = new HashMap<>();

    @Override
    public void addLayoutComponent(String name, Component comp) {
        // Not used by this layout.
    }

    @Override
    public void addLayoutComponent(Component comp, Object constraint) {
        if (constraint == null) {
            constraints.put(comp, new AbsoluteConstraints(0, 0));
            return;
        }

        if (!(constraint instanceof AbsoluteConstraints)) {
            throw new IllegalArgumentException("Constraint must be an instance of AbsoluteConstraints");
        }

        constraints.put(comp, (AbsoluteConstraints) constraint);
    }

    @Override
    public void removeLayoutComponent(Component comp) {
        constraints.remove(comp);
    }

    @Override
    public Dimension preferredLayoutSize(Container parent) {
        return calculateLayoutSize(parent, true);
    }

    @Override
    public Dimension minimumLayoutSize(Container parent) {
        return calculateLayoutSize(parent, false);
    }

    @Override
    public Dimension maximumLayoutSize(Container target) {
        return new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE);
    }

    @Override
    public float getLayoutAlignmentX(Container target) {
        return 0.5f;
    }

    @Override
    public float getLayoutAlignmentY(Container target) {
        return 0.5f;
    }

    @Override
    public void invalidateLayout(Container target) {
        // Nothing to invalidate.
    }

    @Override
    public void layoutContainer(Container parent) {
        synchronized (parent.getTreeLock()) {
            for (Component comp : parent.getComponents()) {
                if (!comp.isVisible()) {
                    continue;
                }

                AbsoluteConstraints c = constraints.get(comp);
                if (c == null) {
                    Dimension size = comp.getPreferredSize();
                    comp.setBounds(comp.getX(), comp.getY(), size.width, size.height);
                    continue;
                }

                Dimension preferred = comp.getPreferredSize();
                int width = c.width >= 0 ? c.width : preferred.width;
                int height = c.height >= 0 ? c.height : preferred.height;
                comp.setBounds(c.x, c.y, width, height);
            }
        }
    }

    private Dimension calculateLayoutSize(Container parent, boolean preferred) {
        synchronized (parent.getTreeLock()) {
            int maxWidth = 0;
            int maxHeight = 0;

            for (Component comp : parent.getComponents()) {
                if (!comp.isVisible()) {
                    continue;
                }

                AbsoluteConstraints c = constraints.get(comp);
                Dimension size = preferred ? comp.getPreferredSize() : comp.getMinimumSize();

                if (c != null) {
                    int width = c.width >= 0 ? c.width : size.width;
                    int height = c.height >= 0 ? c.height : size.height;
                    maxWidth = Math.max(maxWidth, c.x + width);
                    maxHeight = Math.max(maxHeight, c.y + height);
                } else {
                    Rectangle bounds = comp.getBounds();
                    maxWidth = Math.max(maxWidth, bounds.x + size.width);
                    maxHeight = Math.max(maxHeight, bounds.y + size.height);
                }
            }

            Insets insets = parent.getInsets();
            return new Dimension(
                    maxWidth + insets.left + insets.right,
                    maxHeight + insets.top + insets.bottom
            );
        }
    }
}
